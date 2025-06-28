package com.movie.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.movie.beans.Movie;
import com.movie.service.MovieService;

@RestController
public class MovieController {
	
	@Autowired
	MovieService movieService;
	
	@GetMapping("/movies")
	@Cacheable(value = "moviescache")
	public List<Movie> getAllMovies() throws InterruptedException {
		System.out.println("Calling the add method");
		Thread.sleep(1000);
		List<Movie> movies = movieService.getMovies();
		return movies;
	}
	
	@GetMapping("/movie/{actor}")
	@Cacheable(value = "actorcache", condition = "#actor.equals('Robert')")
	public Movie getMovie(@PathVariable String actor) throws InterruptedException {
		Thread.sleep(1000);
		return movieService.getMovie(actor);
	}
	
	@PostMapping("/movie")
	@CacheEvict(value = "moviescache", allEntries = true)
	public void addMovie(@RequestBody Movie movie) {
		movieService.addMovie(movie);
	}
}
