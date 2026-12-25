package com.bookMyShow.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bookMyShow.DTOs.ResponseDtos.ShowSeatsResponse;
import com.bookMyShow.entites.Show_Seats;

public interface ShowSeatsRepository extends JpaRepository<Show_Seats, Long> {

	@Query("SELECT new com.bookMyShow.DTOs.ResponseDtos.ShowSeatsResponse("
	        + "ss.show_seat_id, "
	        + "s.seat_id, "
	        + "s.rowAlphabit, "
	        + "s.seatnumber, "
	        + "s.category, "
	        + "ss.status) "
	        + "FROM Show_Seats ss "
	        + "INNER JOIN ss.seat_id s "
	        + "WHERE ss.show_id.show_id = :showId")
	List<ShowSeatsResponse> GetShowSeats(@Param("showId") Long showId);
	
}