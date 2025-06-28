package com.tutorialsservice.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tutorialsservice.demo.beans.Student;





public interface StudentRepository extends JpaRepository<Student,Integer>{

}
