package com.bookMyShow.DTOs.ResponseDtos;

import java.util.List;

import com.bookMyShow.Enum.SeatBookingStatus;
import com.bookMyShow.Enum.SeatsType;

public record BookingResponse(
		
		Long bookingId,
		Integer totalAmount,
		String  status,
		String theaterName,
		String location,
		Long screenId,
		String screenName,
		Long seatId,
		Character rowAlphabit,
		Integer seatNumber,
		String  category,
		Long showSeatId,
		String moviename,
		String url
		
		
	    
	) {}

