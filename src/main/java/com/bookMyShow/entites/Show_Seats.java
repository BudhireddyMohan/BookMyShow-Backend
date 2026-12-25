package com.bookMyShow.entites;

import java.time.LocalDateTime;

import com.bookMyShow.Enum.SeatBookingStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
public class Show_Seats {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long show_seat_id;

	@ManyToOne
	@JoinColumn( name="show_id" )
	private Shows show_id;

	@ManyToOne
	@JoinColumn(name="seat_id" )
	private Seats seat_id;

	

	@Enumerated(EnumType.STRING)
	private SeatBookingStatus status;

	
	private Long lockedBy;

	private LocalDateTime lockExpiresAt;
	
}
