package com.bookMyShow.DTOs.ResponseDtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDto {

	private SucessResponse registerress;
	private String tokentype;
	private String accesToken;

	private UsersResponseDto userdto;


}
