package com.bookMyShow.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookMyShow.entites.Movies;

public interface MovieRepository extends JpaRepository<Movies, Long> {

}