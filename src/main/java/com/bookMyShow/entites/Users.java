package com.bookMyShow.entites;

import com.bookMyShow.Enum.Roles;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Users {

	@Id
	@GeneratedValue( strategy=GenerationType.IDENTITY )
	private Long user_id;
	private String name;
	private String email;
	private Long phonenumber;
	private String password;


	@Enumerated(EnumType.STRING)
	private Roles role;



}
