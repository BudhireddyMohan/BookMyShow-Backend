package com.bookMyShow.DTOs.ResponseDtos;

import java.util.List;

import com.bookMyShow.DTOs.RequirededDTOs.BookingSeatsDetailsDto;

public record ActuallBookingResponse(
		SucessResponse sucessresponse,
		Integer totalAmount,
		String  status,
		String theaterName,
		String location,
		Long screenId,
		String screenName,
		String moviename,
		String url,
		List<BookingSeatsDetailsDto> bookingseats) {



	
	
	
}
