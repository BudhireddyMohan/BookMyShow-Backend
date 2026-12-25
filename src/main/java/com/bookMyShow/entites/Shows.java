package com.bookMyShow.entites;

import java.time.LocalDateTime;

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
public class Shows {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long show_id;

    @ManyToOne
    @JoinColumn(name="movie_id")
    private Movies movie;

    @ManyToOne
    @JoinColumn(name="screen_id")
    private Screens screen;

    private LocalDateTime startingtime;
    private LocalDateTime endingtime;

    private Integer price;

}
