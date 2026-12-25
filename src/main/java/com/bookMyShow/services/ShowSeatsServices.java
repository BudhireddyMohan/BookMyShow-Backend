package com.bookMyShow.services;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.bookMyShow.DTOs.ResponseDtos.ShowSeatsResponse;
import com.bookMyShow.Repository.ShowSeatsRepository;

@Service
public class ShowSeatsServices {

	final private ShowSeatsRepository showseatsrepo;
	public ShowSeatsServices(ShowSeatsRepository showseatsrepo) {
		this.showseatsrepo=showseatsrepo;
	}
	
	public ResponseEntity<List<ShowSeatsResponse>> GetShowSeats(Long showId) {

	    List<ShowSeatsResponse> seats = showseatsrepo.GetShowSeats(showId);

	    return ResponseEntity.ok(seats);
	}
}
