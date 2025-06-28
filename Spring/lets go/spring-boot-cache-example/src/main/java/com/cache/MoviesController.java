package com.cache;

import java.util.Arrays;
import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cache.model.Customer;
import com.cache.model.Movies;

@RestController
public class MoviesController   
{  
@RequestMapping("/moviesinfo")  
//defines a cache for method's return value  
@Cacheable(value="moviesInfo")  
public List moviesInformation()  
{  
System.out.println("movies information from cache");  
//adding movies detail in the List  
    List detail=Arrays.asList(new Movies(5126890,"titanic","Charlie Puth"),  
                              new Movies(7620015,"GI.joe","robert"));  
return detail;  
}  
}  