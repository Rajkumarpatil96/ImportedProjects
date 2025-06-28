package com.restemp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import com.restemp.dao.CountryDAO;
import com.restemp.entity.Country;
import com.restemp.entity.Student;

@Service
public class CountryService {

	@Autowired
	private CountryDAO dao;

	public List<Country> getCountries() {
		return dao.findAll();

	}

	public Country getCountrybyID(int id) {
		return dao.findById(id).get();
		}

	public String addCountry(Country country) {
		dao.save(country);
		return "New country has been added to Database, whose id number :"+country.getId();
	}
	public String addCountries(List<Country> country) {
		dao.saveAll(country);
		return "All country has been added to Database";
	}


	public String updateCountry(Country country) {
		
		dao.save(country);
		return "ID Number is update :"+country.getId();
	}

	public String deleteCountry(int id) {
		Country country = dao.getById(id);
		dao.delete(country);
		return "ID Number is deleted :"+id;
	}

	
}
