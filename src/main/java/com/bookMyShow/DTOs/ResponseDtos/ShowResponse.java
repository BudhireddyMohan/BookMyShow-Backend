package com.bookMyShow.DTOs.ResponseDtos;

import java.time.LocalDateTime;

public record ShowResponse(
		  Long show_id,
	        String moviename,
	        String screenname,
	        LocalDateTime startingtime,
	        LocalDateTime endingtime,
	        Integer price
		) {

}
