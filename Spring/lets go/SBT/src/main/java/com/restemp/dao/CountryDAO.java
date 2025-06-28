package com.restemp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restemp.entity.Country;



public interface CountryDAO extends JpaRepository<Country, Integer>{
	
	

}
