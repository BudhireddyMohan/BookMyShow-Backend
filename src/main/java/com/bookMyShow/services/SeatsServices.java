package com.bookMyShow.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookMyShow.DTOs.RequestDtos.AddSeatsReq;
import com.bookMyShow.DTOs.ResponseDtos.SeatsResponse;
import com.bookMyShow.DTOs.ResponseDtos.SucessResponse;
import com.bookMyShow.Exceptions.IncorrectId;
import com.bookMyShow.Repository.ScreenRepository;
import com.bookMyShow.Repository.SeatRepository;
import com.bookMyShow.entites.Screens;
import com.bookMyShow.entites.Seats;

@Service
public class SeatsServices {

	
	final private SeatRepository seatsrepo;
	final private ScreenRepository screenrepo;
	public SeatsServices(SeatRepository seatsrepo,ScreenRepository screenrepo) {
		this.seatsrepo=seatsrepo;
		this.screenrepo=screenrepo;
	}
	
	
	
	@Transactional
	public ResponseEntity<SucessResponse> CreateSeats(Long screenId,AddSeatsReq addseats){
		
		Screens screen=screenrepo.findById(screenId).orElseThrow(()-> new IncorrectId("Screen id is invalid"));
		List<Seats> addseatslist = new ArrayList<>();
		for(int i=0;i<addseats.noofseats();i++) {
			Seats seats=new Seats();
			seats.setScreens(screen);
			seats.setRowAlphabit(addseats.rownumber());
			seats.setSeatnumber(i);
			seats.setCategory(addseats.category());
			
			addseatslist.add(seats);
		}
		
		seatsrepo.saveAll(addseatslist);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(new SucessResponse("true", "Seats Added Sucessfully Added Sucessfully"));
	}
	
	
	
	public ResponseEntity<List<SeatsResponse>> GetSeats(Long screenId) {

	    List<Seats> seats = seatsrepo.GetSeats(screenId);

	    return ResponseEntity.status(200).body(
	        seats.stream()
	            .map(seat -> new SeatsResponse(
	                seat.getSeat_id(),
	                seat.getRowAlphabit(),
	                seat.getSeatnumber(),
	                seat.getCategory()
	            ))
	            .toList()
	    );
	}
	
	
	
	
	
}
