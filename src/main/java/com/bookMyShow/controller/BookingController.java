package com.bookMyShow.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RestController;

import com.bookMyShow.DTOs.RequestDtos.Bookingreq;
import com.bookMyShow.DTOs.ResponseDtos.ActuallBookingResponse;
import com.bookMyShow.DTOs.ResponseDtos.BookingResponse;
import com.bookMyShow.Repository.BookingSeatsRepository;
import com.bookMyShow.services.BookingServices;

@RestController
public class BookingController {

	
	final private BookingServices bookingservice;
	
	public   BookingController(BookingServices bookingservice) {
		this.bookingservice=bookingservice;
		
	}
	
	
	
	
	@PostMapping("/user/bookTicket")
	public ResponseEntity<ActuallBookingResponse>  booktickets(@RequestBody Bookingreq bookingreq) {
		
		 Authentication auth =
		            SecurityContextHolder.getContext().getAuthentication();

		    Long userId = Long.valueOf(auth.getName());
		return bookingservice.booktickets(bookingreq,userId);
		
		
	}
	
	
	@GetMapping("/user/bookingHistory")
	public ResponseEntity<List<ActuallBookingResponse>> bookingHistory(){
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		Long userId=Long.valueOf( auth.getName());
		return bookingservice.bookingHistory(userId);
	}
	
	
}
