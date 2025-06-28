package com.movie.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movie.beans.Movie;

public interface MovieRepo extends JpaRepository<Movie, Integer> {

	Movie findByActorName(String actor);

}
