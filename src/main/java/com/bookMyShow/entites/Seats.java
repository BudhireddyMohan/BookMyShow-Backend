package com.bookMyShow.entites;


import com.bookMyShow.Enum.SeatsType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seats {


	@Id
	@GeneratedValue(strategy=  GenerationType.IDENTITY )
	private Long seat_id;

	@ManyToOne
	@JoinColumn(name="screen_id")
	private Screens screens;

	private Character rowAlphabit;
	private Integer seatnumber;

	@Enumerated(EnumType.STRING)
	private SeatsType category;




}
