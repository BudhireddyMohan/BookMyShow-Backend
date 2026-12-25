package com.bookMyShow.entites;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking_Seats {


	@Id
	@GeneratedValue(strategy=  GenerationType.IDENTITY )
	private Long booking_seat_id;

	@ManyToOne
	@JoinColumn(name="booking_id")
	private Bookings booking;

	@ManyToOne
	@JoinColumn( name="show_seat_id" )
	private Show_Seats show_Seat;


}
