package com.bookMyShow.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bookMyShow.DTOs.RequestDtos.AddScreenReq;
import com.bookMyShow.DTOs.ResponseDtos.ScreenResponse;
import com.bookMyShow.DTOs.ResponseDtos.SucessResponse;
import com.bookMyShow.services.ScreenServices;


@RestController
public class ScreenController {



final private ScreenServices screenservice;

public ScreenController(ScreenServices screenservice) {
	this.screenservice=screenservice;
}


	@PostMapping("/admin/theatres/{theatreId}/addscreens")
	public ResponseEntity<SucessResponse> addscreens(@PathVariable Long theatreId, @RequestBody AddScreenReq addsrc){
	return screenservice.addscreens(theatreId, addsrc.Screenname());
	}

	@GetMapping("/theatres/{theatreId}/screens")
	public ResponseEntity<List<ScreenResponse>> GetScreensOfTheater(@PathVariable Long theatreId){
		
		return screenservice.GetScreensOfTheater(theatreId);
		
	}
	
	
	@GetMapping("/screens/{screenId}")
	public ResponseEntity<ScreenResponse> GetScreenById(@PathVariable Long screenId){
		
		return screenservice.GetScreenById(screenId);
		
	}
	
	
}
