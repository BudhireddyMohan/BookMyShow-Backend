package com.bookMyShow.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bookMyShow.entites.Seats;

public interface SeatRepository extends JpaRepository<Seats, Long> {

	
	@Query("select s from Seats s where s.screens.screen_id=:screenId ")
	public List<Seats> GetSeats(@Param("screenId") Long screenId);
	
}