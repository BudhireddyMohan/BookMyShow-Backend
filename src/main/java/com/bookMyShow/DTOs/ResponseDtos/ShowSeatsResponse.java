package com.bookMyShow.DTOs.ResponseDtos;

import com.bookMyShow.Enum.SeatBookingStatus;
import com.bookMyShow.Enum.SeatsType;



public record ShowSeatsResponse(Long show_seat_id,
								Long seat_id,
								Character rowAlphabit,
								Integer seatnumber,
								SeatsType category,
								SeatBookingStatus status) {

}


