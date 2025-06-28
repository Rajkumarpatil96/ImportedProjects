package com.tutorialsservice.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tutorialsservice.demo.beans.Tutorials;





public interface TutorialsRepository extends JpaRepository<Tutorials,Integer>{

}
