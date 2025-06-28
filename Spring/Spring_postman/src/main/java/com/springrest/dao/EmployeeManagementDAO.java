package com.springrest.dao;

import java.util.List;

import com.springrest.model.Employee;

public interface EmployeeManagementDAO {

	public void save(Employee employee);
	
	public int delete(int id);
	
	public Employee get(int id);
	
	public List<Employee> list();
}
