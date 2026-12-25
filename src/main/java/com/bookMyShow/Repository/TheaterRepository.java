package com.bookMyShow.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bookMyShow.entites.Theaters;

public interface TheaterRepository extends JpaRepository<Theaters, Long> {

	
	@Query("select t from Theaters t where t.user.user_id = :userid")
   public List<Theaters> findMyTheaters(@Param("userid") Long userid);
	   
   

}