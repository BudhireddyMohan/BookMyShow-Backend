package com.bookMyShow.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bookMyShow.entites.Screens;

public interface ScreenRepository extends JpaRepository<Screens, Long> {

	
	
	
	@Query("select s from Screens s where s.theaterscreen.theater_id=:theatreId")
	public Optional<List<Screens>> GetScreensOfTheater(@Param("theatreId") Long theatreId);
	
}