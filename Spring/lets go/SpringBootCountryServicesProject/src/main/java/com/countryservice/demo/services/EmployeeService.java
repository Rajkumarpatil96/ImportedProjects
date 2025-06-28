package com.countryservice.demo.services;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

import com.countryservice.demo.beans.Employee;
import com.countryservice.demo.controllers.AddResponse;

public class EmployeeService { 

	static HashMap<Integer,Employee> EmployeeIdMap;
	
	public EmployeeService()
	{
		EmployeeIdMap=new HashMap<Integer,Employee>();
		
		Employee emp1=new Employee(1,"suraj","bade","Suraj@gmail.com");
		Employee emp2=new Employee(2,"gaurav","varma","Gaurav@gmail.com");
		Employee emp3=new Employee(3,"Nitin","pothbare","Nitin@gmail.com");
		
		EmployeeIdMap.put(1, emp1);
		EmployeeIdMap.put(2, emp2);
		EmployeeIdMap.put(3, emp3);
	}
	
	public List getAllEmployee()
	{
		List employee=new LinkedList(EmployeeIdMap.values());
		return employee;
		
	} 
	
	public Employee getEmployeebyID(int id)	
	{
		Employee employee=EmployeeIdMap.get(id);
		return employee;
	}
	
	public Employee getEmployeebyName(String employeeName)	
	{
		Employee employee=null;
		for(int i: EmployeeIdMap.keySet())
		{
				if(EmployeeIdMap.get(i).getFname().equals(employeeName))
					employee=EmployeeIdMap.get(i);
		}
		return employee;
	}
	
	public Employee addEmployee(Employee employee)
	{
		employee.setEmpid(getMaxId());
		EmployeeIdMap.put(employee.getEmpid(), employee);
		return employee;
	}
	
	//Utility Method 
	public static int getMaxId()
	{
		int max=0;
		for(int id:EmployeeIdMap.keySet())
			if(max<=id)
				max=id;
		return max+1;
	}
	
	public Employee updateEmployee(Employee employee)
	{
		if(employee.getEmpid()>0)
			EmployeeIdMap.put(employee.getEmpid(), employee);
		return employee;
	}
	
	public AddResponse deleteEmployee(int id)
	{
		EmployeeIdMap.remove(id);
		AddResponse res=new AddResponse();
		res.setMsg("Employee deleted...");
		res.setId(id);
		return res;
	}
}
