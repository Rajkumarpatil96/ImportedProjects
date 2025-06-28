package com.countryservice.demo.beans;

public class Employee {

	int empid;
	String fname;
	String lname;
	String emial;
	public Employee(int empid, String fname, String lname, String emial) {
		super();
		this.empid = empid;
		this.fname = fname;
		this.lname = lname;
		this.emial = emial;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getFname() {
		return fname;
	}
	public void setFname(String fname) {
		this.fname = fname;
	}
	public String getLname() {
		return lname;
	}
	public void setLname(String lname) {
		this.lname = lname;
	}
	public String getEmial() {
		return emial;
	}
	public void setEmial(String emial) {
		this.emial = emial;
	}
	
	

	
}
