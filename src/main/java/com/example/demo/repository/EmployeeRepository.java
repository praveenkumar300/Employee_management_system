package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Employee;



public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	    List<Employee> findByState(String state);
	    List<Employee> findByRole(String role);
	    List<Employee> findByNameContainingIgnoreCase(String name);
	    List<Employee> findByEmailContainingIgnoreCase(String email);

	    List<Employee> findAllByOrderByExperienceAsc();
	    List<Employee> findAllByOrderByExperienceDesc();
	    List<Employee> findAllByOrderByNameAsc();

}
