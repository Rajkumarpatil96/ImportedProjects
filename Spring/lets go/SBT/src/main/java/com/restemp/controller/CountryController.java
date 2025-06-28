package com.restemp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.restemp.entity.Country;
import com.restemp.entity.Student;
import com.restemp.service.CountryService;



@RestController
public class CountryController {
	
	@Autowired
	private CountryService countryService;
	
	@RequestMapping("/world")
	public String home() {
		return "This is my world page";
	}
	
	@RequestMapping("/whole")
	public List<Country> getStudents(){
		return countryService.getCountries();
	}
	@GetMapping("/getCountries")
	public List getCountries()
	{
		return countryService.getCountries();
	}
	
	@GetMapping("/getCountries/{id}")
	public Country getCountryById(@PathVariable(value="id") int id)
	{
		return countryService.getCountrybyID(id);
	}
	

	@PostMapping("/addCountry")
	public String addCountry(@RequestBody Country country)
	{
		return countryService.addCountry(country);
	}
	@PostMapping("/bulkAddcountry")
	public String addCountries(@RequestBody List<Country> country) {
		return countryService.addCountries(country);
	}
	
	@PutMapping("/updateCountry")
	public String updateCountry(@RequestBody Country country)
	{
		return countryService.updateCountry(country);
	}
	
	@DeleteMapping("/deleteCountry/{id}")
	public String deleteCountry(@PathVariable(value="id") int id)
	{
		return countryService.deleteCountry(id);
	}
}
