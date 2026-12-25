package com.bookMyShow.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bookMyShow.DTOs.RequestDtos.AddSeatsReq;
import com.bookMyShow.DTOs.ResponseDtos.SeatsResponse;
import com.bookMyShow.DTOs.ResponseDtos.SucessResponse;
import com.bookMyShow.services.SeatsServices;



@RestController
public class SeatsController {
  
	
	final private SeatsServices seatsservice;
	public SeatsController(SeatsServices seatsservice) {
		this.seatsservice=seatsservice;
	}
	
	
	
	
	
	@PostMapping("/admin/screens/{screenId}/createseats")
	public ResponseEntity<SucessResponse> CreateSeats(@PathVariable Long screenId,@RequestBody AddSeatsReq addseats ){
		
		return seatsservice.CreateSeats(screenId, addseats);
	}
	
	
	
	@GetMapping("/screens/{screenId}/seats")
	public ResponseEntity<List<SeatsResponse>> GetSeats(@PathVariable Long screenId ){
		return seatsservice.GetSeats(screenId);
	}
	
}
