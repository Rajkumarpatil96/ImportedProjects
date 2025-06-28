package com.movie.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movie.beans.Movie;
import com.movie.repo.MovieRepo;

@Service
public class MovieService {
	
	@Autowired
	MovieRepo movieRepo;
	
	public List<Movie> getMovies() {
		return movieRepo.findAll();
	}
	
	public Movie getMovie(String actor) {
		return movieRepo.findByActorName(actor);
	}
	
	public void addMovie(Movie movie) {
		movieRepo.save(movie);
	}
}
