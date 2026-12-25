package com.bookMyShow.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.bookMyShow.DTOs.ResponseDtos.ScreenResponse;
import com.bookMyShow.DTOs.ResponseDtos.SucessResponse;
import com.bookMyShow.Exceptions.IncorrectId;
import com.bookMyShow.Repository.ScreenRepository;
import com.bookMyShow.Repository.TheaterRepository;
import com.bookMyShow.entites.Screens;
import com.bookMyShow.entites.Theaters;

@Service
public class ScreenServices {

	
	final private ScreenRepository screenrepo;
	final private TheaterRepository theaterrepo;
	public ScreenServices(ScreenRepository screenrepo,TheaterRepository theaterrepo) {
		this.screenrepo=screenrepo;
		this.theaterrepo=theaterrepo;
	}
	
	public ResponseEntity<SucessResponse> addscreens(Long theaterid,String Screenname){
		
		Screens screen=new Screens();
		screen.setScreenname(Screenname);
		Optional<Theaters> theater=theaterrepo.findById(theaterid);
		if(theater.isPresent()) {
			screen.setTheaterscreen(theater.get());
			screenrepo.save(screen);
			SucessResponse sucess=new SucessResponse("true", "Screen Added Sucessfully");
			return ResponseEntity.status(HttpStatus.CREATED).body(sucess);
		}
		
		SucessResponse sucess=new SucessResponse("false", "Screen Added Un Sucessfully");
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(sucess);
		
		
	}
	
	
	public ResponseEntity<List<ScreenResponse>> GetScreensOfTheater(Long theatreId) {

	    Optional<List<Screens>> screens = screenrepo.GetScreensOfTheater(theatreId);

	    if (screens.isPresent()) {

	        return ResponseEntity.status(200).body(
	            screens.get().stream()
	                .map(screen -> new ScreenResponse(
	                    screen.getScreen_id(),
	                    screen.getScreenname()
	                ))
	                .toList()
	        );
	    }

	    return ResponseEntity.status(200).body(new ArrayList<>());
	}
	
	
	
	
	public ResponseEntity<ScreenResponse> GetScreenById(Long screenId) {

	    Screens screen = screenrepo.findById(screenId)
	            .orElseThrow(() -> new IncorrectId("incorrect screen Id"));

	    return ResponseEntity.status(200).body(
	            new ScreenResponse(
	                    screen.getScreen_id(),
	                    screen.getScreenname()
	            )
	    );
	}
	
	
}
