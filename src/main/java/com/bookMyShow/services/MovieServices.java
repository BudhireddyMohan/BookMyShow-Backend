package com.bookMyShow.services;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.bookMyShow.DTOs.RequestDtos.MovieRequest;
import com.bookMyShow.DTOs.ResponseDtos.SucessResponse;
import com.bookMyShow.Exceptions.IncorrectId;
import com.bookMyShow.Repository.MovieRepository;
import com.bookMyShow.entites.Movies;

@Service
public class MovieServices {

	final private MovieRepository movierepo;
	public MovieServices(MovieRepository movierepo) {
		this.movierepo=movierepo;
	}


	public ResponseEntity<SucessResponse>  addmovie(MovieRequest moviereq){
		Movies movie=new Movies();
		movie.setMoviename(moviereq.moviename());
		movie.setDescription(moviereq.description());
		movie.setImageurl(moviereq.imageurl());

		movierepo.save(movie);
		SucessResponse sucess=new SucessResponse("true", "Movie Added Sucessfully");
		return ResponseEntity.status(HttpStatus.CREATED).body(sucess);
	}


	public ResponseEntity<List<Movies>> GetAllMovies(){

		 return ResponseEntity.status(200).body(movierepo.findAll())   ;
	}



	public ResponseEntity<Movies> GetMovieById(Long movieid){

		Optional<Movies> movie= movierepo.findById(movieid);
		if(movie.isPresent()) {
			return ResponseEntity.status(200).body(movierepo.findById(movieid).get());
		}

		 throw new IncorrectId("in correct movieid");


	}





}
