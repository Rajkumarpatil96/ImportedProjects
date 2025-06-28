package com.nexwave.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nexwave.dto.CustomerDetailsDto;
import com.nexwave.service.iface.CustomerDetailsIface;
import com.nexwave.util.ApiResponse;

@RestController
public class CustomerDetailsController {
	
	@Autowired
	CustomerDetailsIface customerDetailsIface;
	
	@PostMapping("/api/post/register/customber")
	public ApiResponse registerCustomer(@RequestBody CustomerDetailsDto customerDetailsDto) {
		
		return customerDetailsIface.registerCustomer(customerDetailsDto);
		
	}
	
	@PutMapping("/api/put/update/customber")
	public ApiResponse updateCustomer(@RequestBody CustomerDetailsDto customerDetailsDto) {
		
		return customerDetailsIface.updateCustomer(customerDetailsDto);
		
	}
	
	@GetMapping("/api/get/customer/details/{id}")
	public ApiResponse getCustmberDetails(@PathVariable("id") int id) {
		
		return customerDetailsIface.getCustromerDetailById(id);
		
	}
	@DeleteMapping("/api/delete/customer/details/{id}")
	public ApiResponse deletecustomerById(@PathVariable(value="id") int id)
	{
		return customerDetailsIface.deletecustomer(id);
		
	}
	
}
