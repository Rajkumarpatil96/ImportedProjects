package com.countryservice.demo.controllers;

import java.util.List;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.countryservice.demo.beans.Employee;
import com.countryservice.demo.services.EmployeeService;

@RestController
public class EmployeeController {

	// @Autowired(required=true)
	EmployeeService EmployeeService = new EmployeeService();

	@GetMapping("/getEmployee")
	public List getEmployee() {
		return EmployeeService.getAllEmployee();
	}

	@GetMapping("/getEmployee/{id}")
	public Employee getEmployeeById(@PathVariable(value = "id") int id) {
		return EmployeeService.getEmployeebyID(id);
	}

	@GetMapping("/getEmployee/Employeename")
	public Employee getEmployeeByName(@RequestParam(value = "name") String employeeName) {
		return EmployeeService.getEmployeebyName(employeeName);
	}

	@PostMapping("/addEmployee")
	public Employee addEmployee(@RequestBody Employee employee) {
		return EmployeeService.addEmployee(employee);
	}

	@PutMapping("/updateEmployee")
	public Employee updateEmployee(@RequestBody Employee employee) {
		return EmployeeService.updateEmployee(employee);
	}

	@DeleteMapping("/deleteEmployee/{id}")
	public AddResponse deleteEmployee(@PathVariable(value = "id") int id) {
		return EmployeeService.deleteEmployee(id);
	}
}
