package com.bookMyShow.DTOs.RequestDtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterDto {


	private String name;
	private String email;
	private Long phonenumber;
	private String password;

}
