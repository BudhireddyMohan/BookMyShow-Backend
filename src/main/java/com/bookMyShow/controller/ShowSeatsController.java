package com.bookMyShow.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.bookMyShow.DTOs.ResponseDtos.ShowSeatsResponse;
import com.bookMyShow.services.ShowSeatsServices;

@RestController 
public class ShowSeatsController {

	
	private final ShowSeatsServices showseatsservice;
	public ShowSeatsController(ShowSeatsServices showseatsservice) {
		this.showseatsservice=showseatsservice;
	}
	
	
	@GetMapping("/shows/{showId}/seats")
	public ResponseEntity<List<ShowSeatsResponse>> GetShowSeats(
	        @PathVariable Long showId) {

	    return showseatsservice.GetShowSeats(showId);
	}
	
	
}
