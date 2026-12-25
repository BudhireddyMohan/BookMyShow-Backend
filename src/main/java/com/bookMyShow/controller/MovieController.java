package com.bookMyShow.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bookMyShow.DTOs.RequestDtos.MovieRequest;
import com.bookMyShow.DTOs.ResponseDtos.SucessResponse;
import com.bookMyShow.entites.Movies;
import com.bookMyShow.services.MovieServices;

@RestController
public class MovieController {


	final private MovieServices movieservices;


	public MovieController(MovieServices movieservices) {
		this.movieservices=movieservices;
	}



	@PostMapping("/superadmin/AddMovie")
	public ResponseEntity<SucessResponse> addmovie(@RequestBody MovieRequest moviereq){

		return movieservices.addmovie(moviereq);

	}

	@GetMapping("/movies")
	public ResponseEntity<List<Movies>> GetAllMovies(){
		return movieservices.GetAllMovies();
	}



	@GetMapping("/movies/{movieid}")
	public ResponseEntity<Movies> GetMovieById(@PathVariable Long movieid){

		return movieservices.GetMovieById(movieid);

	}








}
