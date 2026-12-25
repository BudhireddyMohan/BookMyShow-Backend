package com.bookMyShow.DTOs.ResponseDtos;

import com.bookMyShow.Enum.Roles;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsersResponseDto {

	private  Long user_id;
	private String name;
	private String email;
	private Long phonenumber;
	private Roles role;

}
