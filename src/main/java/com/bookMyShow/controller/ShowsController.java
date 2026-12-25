package com.bookMyShow.controller;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bookMyShow.DTOs.RequestDtos.CreateShowreq;
import com.bookMyShow.DTOs.ResponseDtos.Responseresultshows;
import com.bookMyShow.DTOs.ResponseDtos.ShowResponse;
import com.bookMyShow.DTOs.ResponseDtos.SucessResponse;
import com.bookMyShow.services.ShowsServices;

@RestController
public class ShowsController {

	
	final private ShowsServices showservice;
	public ShowsController(ShowsServices showservice) {
		this.showservice=showservice;
	}
	
	
	@PostMapping("/admin/createShows")
	public ResponseEntity<SucessResponse> createShow(@RequestBody CreateShowreq createshow){
		return showservice.createShow(createshow);
	}
	
	
	
	@GetMapping("/shows")
	public ResponseEntity<List<Responseresultshows>> GetShows(
	        @RequestParam Long movieId,
	        @RequestParam String city,
	        @RequestParam LocalDate date) {

	    return showservice.GetShows(movieId, city, date);
	}
	
	
	
	
	
	
	
	
	@GetMapping("/theatres/{theatreId}/shows")
public ResponseEntity<List<ShowResponse>> GetShowsbyTheatreId(@PathVariable Long theatreId,  @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date){
		
		return showservice.GetShowsbyTheatreId(theatreId,date);
		
	}
	
	
	
	@GetMapping("/shows/{showId}")
	public ResponseEntity<ShowResponse>  GetShowDetailsByShowId(@PathVariable Long showId){
		return showservice.GetShowDetailsByShowId(showId);
		
		
	}
	
	
	
	
	
	
	
}
