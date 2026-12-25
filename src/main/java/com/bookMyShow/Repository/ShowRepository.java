package com.bookMyShow.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bookMyShow.DTOs.ResponseDtos.Responseresultshows;
import com.bookMyShow.DTOs.ResponseDtos.ShowResponse;
import com.bookMyShow.entites.Shows;


public interface ShowRepository extends JpaRepository<Shows, Long> {

	
	@Query("select new com.bookMyShow.DTOs.ResponseDtos.Responseresultshows("
		     + "s.show_id, "
		     + "s.movie.moviename, "
		     + "s.screen.screenname, "
		     + "s.screen.theaterscreen.name, "
		     + "s.screen.theaterscreen.location, "
		     + "s.startingtime, "
		     + "s.endingtime, "
		     + "s.price) "
		     + "from Shows s where s.movie.movie_id = :movieId "
		     + "and s.screen.theaterscreen.location = :city "
		     + "and s.startingtime >= :startDate "
		     + "and s.startingtime < :endDate")
		public List<Responseresultshows> GetShows(
		        @Param("movieId") Long movieId,
		        @Param("city") String city,
		        @Param("startDate") LocalDateTime startDate,
		        @Param("endDate") LocalDateTime endDate);
//
//	use bookmyshow;
//	select * from theaters t inner  join screens s on 1= s.theater_id 
//	inner join shows sh on s.screen_id=sh.screen_id 
//	inner join movies m on sh.movie_id=m.movie_id;



	@Query("select new com.bookMyShow.DTOs.ResponseDtos.ShowResponse("
	        + "sh.show_id, "
	        + "m.moviename, "
	        + "s.screenname, "
	        + "sh.startingtime, "
	        + "sh.endingtime, "
	        + "sh.price) "
	        + "from Theaters t "
	        + "INNER JOIN Screens s on t.theater_id = s.theaterscreen.theater_id "
	        + "INNER JOIN Shows sh on s.screen_id = sh.screen.screen_id "
	        + "INNER JOIN Movies m on m.movie_id = sh.movie.movie_id "
	        + "where t.theater_id = :theatreId "
	        + "and DATE(sh.startingtime) = :date")
	public List<ShowResponse> GetShowsbyTheatreId(
	        @Param("theatreId") Long theatreId,
	        @Param("date") LocalDate date);


	
	@Query(value = "SELECT "
			+ "sh.show_id,"
			+ " m.moviename,"
			+ " s.screenname, " +
	        "sh.startingtime,"
	        + " sh.endingtime,"
	        + " sh.price " +
	        "FROM shows sh " +
	        "INNER JOIN movies m ON sh.movie_id = m.movie_id " +
	        "INNER JOIN screens s ON sh.screen_id = s.screen_id " +
	        "WHERE sh.show_id = :showid",
	        nativeQuery = true)
public ShowResponse GetShowDetailsByShowId(@Param("showid") Long showid);

}