package com.bookMyShow.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.bookMyShow.DTOs.RequestDtos.TheaterReq;
import com.bookMyShow.DTOs.ResponseDtos.SucessResponse;
import com.bookMyShow.DTOs.ResponseDtos.TheaterResponseDto;
import com.bookMyShow.Exceptions.IncorrectId;
import com.bookMyShow.Repository.TheaterRepository;
import com.bookMyShow.Repository.UserRepository;
import com.bookMyShow.entites.Theaters;

@Service
public class TheaterServices {


	private final UserRepository userrepo;
	private final TheaterRepository threaterrepo;

	public TheaterServices(UserRepository userrepo,TheaterRepository threaterrepo) {
		this.userrepo=userrepo;
		this.threaterrepo=threaterrepo;
	}

	public ResponseEntity<SucessResponse> RegisterThreater(TheaterReq threterreq){

		Theaters theater=new Theaters();
		theater.setName(threterreq.threatername());
		theater.setLocation(threterreq.location());
		theater.setUser(userrepo.findById(threterreq.userid()).get());
		threaterrepo.save(theater);
		return ResponseEntity.status(HttpStatus.CREATED).body(new SucessResponse("true", "Movie Added Sucessfully"));
	}



	public ResponseEntity<List<TheaterResponseDto>> getTheatres(){
		List<Theaters> theatres = threaterrepo.findAll();

		List<TheaterResponseDto> res;

        res= theatres.stream()
                .map(theater -> new TheaterResponseDto(
                        theater.getTheater_id(),
                        theater.getName(),
                        theater.getLocation()
                ))
                .toList();
         return ResponseEntity.status(200).body(res);
	}


	public TheaterResponseDto getTheatreById(Long theatreId) {

	    Theaters theater = threaterrepo.findById(theatreId)
	            .orElseThrow(() -> new IncorrectId("in correct threater Id"));

	    return new TheaterResponseDto(
	            theater.getTheater_id(),
	            theater.getName(),
	            theater.getLocation()
	    );


	}


	public ResponseEntity<List<TheaterResponseDto>> getTheaterOfAdmin(Long userid) {

	    List<Theaters> theater =
	            threaterrepo.findMyTheaters(userid);

	    List<TheaterResponseDto> res= theater.stream()
	            .map(theateres -> new TheaterResponseDto(
	                    theateres.getTheater_id(),
	                    theateres.getName(),
	                    theateres.getLocation()
	            ))
	            .toList();


	return ResponseEntity.status(200).body(res);


}}
