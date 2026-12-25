package com.bookMyShow.services;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bookMyShow.DTOs.RequestDtos.LoginRequestDto;
import com.bookMyShow.DTOs.RequestDtos.RegisterDto;
import com.bookMyShow.DTOs.ResponseDtos.LoginResponseDto;
import com.bookMyShow.DTOs.ResponseDtos.SucessResponse;
import com.bookMyShow.DTOs.ResponseDtos.UsersResponseDto;
import com.bookMyShow.Enum.Roles;
import com.bookMyShow.Exceptions.IncorrectCredintiels;
import com.bookMyShow.Repository.UserRepository;
import com.bookMyShow.entites.Users;
import com.bookMyShow.security.JwtSecurity;



@Service
public class AuthService {




	private final UserRepository userrepo;
	 private final PasswordEncoder passwordEncoder;
	 private final JwtSecurity jswtsecurity;



	    public AuthService(PasswordEncoder passwordEncoder,UserRepository userrepo,JwtSecurity jswtsecurity) {
	        this.passwordEncoder = passwordEncoder;
	        this.userrepo=userrepo;
	        this.jswtsecurity=jswtsecurity;

	    }





	public ResponseEntity<SucessResponse> register(RegisterDto registerdto) {
		Users user=new Users();
		user.setName(registerdto.getName());
		user.setEmail(registerdto.getEmail());
		user.setPhonenumber(registerdto.getPhonenumber());
		user.setPassword(passwordEncoder.encode(registerdto.getPassword()));
		user.setRole(Roles.USER);
		userrepo.save(user);
		SucessResponse registerres=new SucessResponse();
		registerres.setSucess("true");
		registerres.setMsg("register sucessfully");


		return ResponseEntity.status(HttpStatus.CREATED).body(registerres);

	}



	public  ResponseEntity<LoginResponseDto> login(LoginRequestDto loginreq){

	       Optional<Users> user=userrepo.findByEmail(loginreq.Email());
	       if(user.isPresent()) {
	    	    if(user.get().getEmail().equals(loginreq.Email()) && passwordEncoder.matches(loginreq.password(), user.get().getPassword())) {
	    	    	String jwttoken =jswtsecurity.generateJwt(user.get());
	    	    	UsersResponseDto userdetails=new UsersResponseDto();
	    	    	userdetails.setUser_id(user.get().getUser_id());
	    	    	userdetails.setName(user.get().getName());
	    	    	userdetails.setEmail(user.get().getEmail());
	    	    	userdetails.setPhonenumber(user.get().getPhonenumber());
	    	    	userdetails.setRole(user.get().getRole());
	    	    	LoginResponseDto res=new LoginResponseDto(new SucessResponse("true","login sucessfull"),"Bearer",jwttoken,userdetails);

	    	    	return ResponseEntity.status(200).body(res);
	    	    }
	       }

	     throw new IncorrectCredintiels("incorrect login details");
	}







}
