package com.bookMyShow.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bookMyShow.DTOs.RequestDtos.TheaterReq;
import com.bookMyShow.DTOs.ResponseDtos.SucessResponse;
import com.bookMyShow.DTOs.ResponseDtos.TheaterResponseDto;
import com.bookMyShow.services.TheaterServices;



@RestController
public class TheaterController {

	private TheaterServices theaterservice;
	public TheaterController(TheaterServices theaterservice) {
		this.theaterservice=theaterservice;
	}


	@PostMapping("/admin/RegisterThreater")
	public ResponseEntity<SucessResponse> RegisterThreater(@RequestBody TheaterReq threterreq){
      System.out.println("hited the api");
		return theaterservice.RegisterThreater(threterreq);

	}


	@GetMapping("/theatres")
	public ResponseEntity<List<TheaterResponseDto>> getTheatres(){
		return theaterservice.getTheatres();
	}



	@GetMapping("/theatres/{theatreId}")
	public ResponseEntity<TheaterResponseDto> getTheatreById(
	        @PathVariable Long theatreId) {

	    return ResponseEntity.ok(
	            theaterservice.getTheatreById(theatreId)
	    );
	}



	@GetMapping("/admin/theatres/my")
	public ResponseEntity<List<TheaterResponseDto>> getTheaterOfAdmin(){


		Authentication  auth=	SecurityContextHolder.getContext().getAuthentication();
		Long userid=  Long.valueOf( auth.getName());
		return theaterservice.getTheaterOfAdmin(userid);


	}


}
