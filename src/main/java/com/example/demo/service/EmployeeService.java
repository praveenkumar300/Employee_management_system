package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

//    public Employee save(Employee emp) {
//        return repository.save(emp);
//    }
    
    public String save(Employee emp) {
        repository.save(emp);
        return "success";
    }

    public List<Employee> getAll() {
        return repository.findAll();
    }

    public Employee getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public String delete(Long id) {
    	if (repository.existsById(id)) {
    		repository.deleteById(id);
    		return "deleted Successfuly";
    	}else {
    		return "No Record exists.";
    	}
    }

//    public Employee update(Long id, Employee updated) {
//        Employee emp = getById(id);
//        if (emp != null) {
//            emp.setName(updated.getName());
//            emp.setRole(updated.getRole());
//            emp.setEmail(updated.getEmail());
//            emp.setMobile(updated.getMobile());
//            emp.setExperience(updated.getExperience());
//            emp.setState(updated.getState());
//            return repository.save(emp);
//        }
//        return null;
//    }

    // New Features
    public List<Employee> getByRole(String role) {
        return repository.findByRole(role);
    }

    public List<Employee> getByState(String state) {
        return repository.findByState(state);
    }

    public List<Employee> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    public List<Employee> searchByEmail(String email) {
        return repository.findByEmailContainingIgnoreCase(email);
    }

    public List<Employee> sortByExperienceAsc() {
        return repository.findAllByOrderByExperienceAsc();
    }

    public List<Employee> sortByExperienceDesc() {
        return repository.findAllByOrderByExperienceDesc();
    }

    public List<Employee> sortByNameAsc() {
        return repository.findAllByOrderByNameAsc();
    }
}

