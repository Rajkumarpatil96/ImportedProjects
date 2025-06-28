package com.movie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableCaching
public class MovieCacheApplication {

	public static void main(String[] args) {
		SpringApplication.run(MovieCacheApplication.class, args);
	}

}
