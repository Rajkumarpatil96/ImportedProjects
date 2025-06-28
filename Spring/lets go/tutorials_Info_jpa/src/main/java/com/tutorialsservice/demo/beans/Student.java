package com.tutorialsservice.demo.beans;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Student")
public class Student {

	@Id
	@Column(name="ID")
	int did;
	
	@Column(name="NAME")
	String stuname;
	
	@Column(name="PASSPORT_NUMBER")
	String passnum;
	
	public Student(int did, String stuname, String passnum) {
		super();
		this.did = did;
		this.stuname = stuname;
		this.passnum = passnum;
	}
	public Student() {
		
	}
	public int getDid() {
		return did;
	}
	public void setDid(int did) {
		this.did = did;
	}
	public String getStuname() {
		return stuname;
	}
	public void setStuname(String stuname) {
		this.stuname = stuname;
	}
	public String getPassnum() {
		return passnum;
	}
	public void setPassnum(String passnum) {
		this.passnum = passnum;
	}
	
	

}
