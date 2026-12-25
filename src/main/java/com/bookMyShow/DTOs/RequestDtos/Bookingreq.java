package com.bookMyShow.DTOs.RequestDtos;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor


public class Bookingreq {
	
   Long showId;
   List<Long> showSeatIds;
   
}
