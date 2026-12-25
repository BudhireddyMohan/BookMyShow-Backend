package com.bookMyShow.services;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookMyShow.DTOs.RequestDtos.CreateShowreq;
import com.bookMyShow.DTOs.ResponseDtos.Responseresultshows;
import com.bookMyShow.DTOs.ResponseDtos.ShowResponse;
import com.bookMyShow.DTOs.ResponseDtos.SucessResponse;
import com.bookMyShow.Enum.SeatBookingStatus;
import com.bookMyShow.Exceptions.IncorrectId;
import com.bookMyShow.Repository.MovieRepository;
import com.bookMyShow.Repository.ScreenRepository;
import com.bookMyShow.Repository.SeatRepository;
import com.bookMyShow.Repository.ShowRepository;
import com.bookMyShow.Repository.ShowSeatsRepository;
import com.bookMyShow.entites.Movies;
import com.bookMyShow.entites.Screens;
import com.bookMyShow.entites.Seats;
import com.bookMyShow.entites.Show_Seats;
import com.bookMyShow.entites.Shows;

@Service
public class ShowsServices {

	
	final private MovieRepository movierepo;
	final private ShowRepository showsrepo;
	final private ScreenRepository screenrepo;
	final private SeatRepository seatsrepo;
	final private ShowSeatsRepository showseatrepo;
	
	public ShowsServices(MovieRepository movierepo,ShowRepository showsrepo,ScreenRepository screenrepo,SeatRepository seatsrepo,ShowSeatsRepository showseatrepo) {
		this.movierepo=movierepo;
		this.showsrepo=showsrepo;
		this.screenrepo=screenrepo;
		this.seatsrepo=seatsrepo;
		this.showseatrepo=showseatrepo;
	}
	
	
	@Transactional
	public ResponseEntity<SucessResponse> createShow(CreateShowreq createshow){
		Shows newshow=new Shows();
		
		 Movies movie=movierepo.findById(createshow.movieId()).orElseThrow(()->new IncorrectId("incorrect movieid"));
		newshow.setMovie(movie);
		
		
		Screens screen=screenrepo.findById(createshow.screenId()).orElseThrow(()->new IncorrectId("incorrect Screen id"));
		newshow.setScreen(screen);
		
		newshow.setStartingtime(createshow.startingtime());
		newshow.setEndingtime(createshow.endingtime());
		newshow.setPrice(createshow.price());
		
		
		Shows createdshow=showsrepo.save(newshow);
		
		List<Seats> gettingseats=seatsrepo.GetSeats(createshow.screenId());
		
		List<Show_Seats> createingphysicalseats=new ArrayList<>();
		
		gettingseats.forEach((seat)->{
			
			Show_Seats avalbleseat=new Show_Seats();
			
			avalbleseat.setShow_id(createdshow);
			avalbleseat.setSeat_id(seat);
			avalbleseat.setStatus(SeatBookingStatus.AVAILABLE);
			
			createingphysicalseats.add(avalbleseat);
			
		});
		
		showseatrepo.saveAll(createingphysicalseats);
		
		SucessResponse sucess=new SucessResponse("true", "Show Created  Sucessfully");
		return ResponseEntity.status(HttpStatus.CREATED).body(sucess);
		
		
		
	}
	
	
	
	
	public ResponseEntity<List<Responseresultshows>> GetShows(
	        Long movieId, String city, LocalDate date) {

	    LocalDateTime startDate = date.atStartOfDay();
	    LocalDateTime endDate = date.plusDays(1).atStartOfDay();

	    List<Responseresultshows> shows = showsrepo.GetShows(
	            movieId, city, startDate, endDate);

	    return ResponseEntity.status(200).body(shows);
	}
	

	
	public ResponseEntity<List<ShowResponse>> GetShowsbyTheatreId(Long theatreId,LocalDate  date){
		
		
		return ResponseEntity.status(200).body( showsrepo.GetShowsbyTheatreId(theatreId, date) ) ;
		
		
	}
	
	
	public ResponseEntity<ShowResponse>GetShowDetailsByShowId(Long showid){
		return ResponseEntity.status(200).body(showsrepo.GetShowDetailsByShowId(showid));
	}
	
	
	
	
	
}
