package com.bookMyShow.entites;

import jakarta.persistence.Entity;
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
@AllArgsConstructor
@NoArgsConstructor
public class Theaters {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private Long theater_id;
	private String name;
	private String location;


	@ManyToOne
	@JoinColumn( name="owner_id" )
	private Users user;
}
