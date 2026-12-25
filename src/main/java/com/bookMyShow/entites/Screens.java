package com.bookMyShow.entites;

import java.util.Optional;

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
public class Screens {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)



private Long screen_id;
private String screenname;


@ManyToOne


@JoinColumn(name = "theater_id")
private  Theaters theaterscreen;


}
