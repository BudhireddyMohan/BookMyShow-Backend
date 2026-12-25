package com.bookMyShow.DTOs.RequestDtos;

import com.bookMyShow.Enum.SeatsType;

public record AddSeatsReq(
	    Character rownumber,
	    Integer noofseats,
	    SeatsType category
	) {}
