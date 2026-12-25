package com.bookMyShow.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bookMyShow.DTOs.ResponseDtos.BookingResponse;
import com.bookMyShow.entites.Booking_Seats;


public interface BookingSeatsRepository extends JpaRepository<Booking_Seats, Long> {

	
	
	
	
	@Query(value="select b.booking_id,b.totalamount, ss.status ,t.name, "
	        + "t.location, sc.screen_id,sc.screenname, "
	        + " s.seat_id,s.row_alphabit,s.seatnumber, "
	        + " s.category,ss.show_seat_id,m.moviename,m.imageurl  from bookings b "
	        + " inner join booking_seats bs "
	        + "on b.booking_id=bs.booking_id "
	        + "inner join show_seats ss "
	        + "on bs.show_seat_id=ss.show_seat_id "
	        + "inner join shows sh "
	        + "on ss.show_id= sh.show_id "
	        + "inner join movies m "
	        + "on m.movie_id=sh.movie_id "
	        + "inner join seats s "
	        + "on s.seat_id=ss.seat_id "
	        + "inner join screens sc "
	        + "on s.screen_id=sc.screen_id "
	        + "inner join theaters t "
	        + "on t.theater_id=sc.theater_id "
	        + "where b.booking_id=:bookingId;",nativeQuery=true)
	List<BookingResponse> getBookingDetails(@Param("bookingId") Long bookingId);
	
	
	
	@Query(value="select bookings.booking_id from bookings where user_id=:userid", nativeQuery=true)
	Optional<List<Long>> getBookingIds(@Param("userid") Long userid);
	
	
	
}