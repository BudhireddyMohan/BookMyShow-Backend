package com.bookMyShow.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bookMyShow.DTOs.RequestDtos.LoginRequestDto;
import com.bookMyShow.DTOs.RequestDtos.RegisterDto;
import com.bookMyShow.DTOs.ResponseDtos.LoginResponseDto;
import com.bookMyShow.DTOs.ResponseDtos.SucessResponse;
import com.bookMyShow.services.AuthService;

@RestController
public class AuthController {


	final private AuthService authservice;
//	@Autowired
//	private PasswordEncoder passwordEncoder;
	public AuthController(AuthService authservice) {
		this.authservice=authservice;
	}



	@PostMapping("/register")
	public ResponseEntity<SucessResponse> register(@RequestBody RegisterDto registerdto) {
		return authservice.register(registerdto);
	}

	@PostMapping("/login")
	public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginreq){
		// String encoded = passwordEncoder.encode("Admin@123");
		//    System.out.println(encoded);
		return authservice.login(loginreq);

	}
}
