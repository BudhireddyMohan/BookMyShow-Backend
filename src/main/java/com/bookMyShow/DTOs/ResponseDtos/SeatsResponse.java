package com.bookMyShow.DTOs.ResponseDtos;

import com.bookMyShow.Enum.SeatsType;

public record SeatsResponse(Long seat_id,Character rowAlphabit,Integer seatnumber,SeatsType category) {

}
