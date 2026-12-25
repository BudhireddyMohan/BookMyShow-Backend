package com.bookMyShow.DTOs.RequirededDTOs;

import com.bookMyShow.Enum.SeatsType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@AllArgsConstructor
@NoArgsConstructor
public class PriceCalDto {

	Long show_seat_id;
	Integer price;
	SeatsType seattype;
	
}


//ss.show_seat_id,
//sh.price,
//se.category
