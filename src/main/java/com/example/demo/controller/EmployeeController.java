package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;
    
    @PostMapping("/employee")
    public ResponseEntity<String> add(@RequestBody Employee emp) {
        String status =  service.save(emp);
        return new ResponseEntity<>(status, HttpStatus.CREATED);
    }

    @GetMapping("/allEmployees")
    public ResponseEntity<List<Employee>> getAll(){
    	List<Employee> emp = service.getAll();
    	return new ResponseEntity<>(emp, HttpStatus.OK);
    }
//    public List<Employee> getAll() {
//        return service.getAll();
//    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(@PathVariable Long id){
    	Employee emp = service.getById(id);
    	return new ResponseEntity<>(emp, HttpStatus.OK);
    }
//    public Employee getById(@PathVariable Long id) {
//        return service.getById(id);
//    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> save(@RequestBody Employee emp) {
        String status = service.save(emp);
        return new ResponseEntity<>(status, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        String status = service.delete(id);
        return new ResponseEntity<>(status,HttpStatus.OK);
    }

 // Search & Filter
    @GetMapping("/search/name")
    public ResponseEntity<List<Employee>> searchByName(@RequestParam String name) {
        List<Employee> emp = service.searchByName(name);
        return new ResponseEntity<>(emp, HttpStatus.OK);
    }

    @GetMapping("/search/email")
    public ResponseEntity<List<Employee>> searchByEmail(@RequestParam String email) {
    	List<Employee> emp = service.searchByEmail(email);
    	return new ResponseEntity<>(emp,HttpStatus.OK);
    }

    @GetMapping("/filter/role")
    public ResponseEntity<List<Employee>> getByRole(@RequestParam String role) {
    	List<Employee> emp = service.getByRole(role);
    	return new ResponseEntity<List<Employee>>(emp,HttpStatus.OK);
    }

    @GetMapping("/filter/state")
    public ResponseEntity<List<Employee>> getByState(@RequestParam String state) {
    	List<Employee> emp = service.getByState(state);
    	return new ResponseEntity<List<Employee>>(emp,HttpStatus.OK);
    }

    // Sorting
    @GetMapping("/sort/experience/asc")
    public ResponseEntity<List<Employee>> sortByExperienceAsc() {
    	List<Employee> emp = service.sortByExperienceAsc();
    	return new ResponseEntity<List<Employee>>(emp,HttpStatus.OK);
    }

    @GetMapping("/sort/experience/desc")
    public ResponseEntity<List<Employee>> sortByExperienceDesc() {
        List<Employee> emp = service.sortByExperienceDesc();
        return new ResponseEntity<List<Employee>>(emp,HttpStatus.OK);
    }

    @GetMapping("/sort/name/asc")
    public ResponseEntity<List<Employee>> sortByNameAsc() {
    	List<Employee> emp = service.sortByNameAsc();
    	return new ResponseEntity<List<Employee>>(emp,HttpStatus.OK);
    }
//    // Search & Filter
//    @GetMapping("/search/name")
//    public List<Employee> searchByName(@RequestParam String name) {
//        return service.searchByName(name);
//    }
//
//    @GetMapping("/search/email")
//    public List<Employee> searchByEmail(@RequestParam String email) {
//        return service.searchByEmail(email);
//    }
//
//    @GetMapping("/filter/role")
//    public List<Employee> getByRole(@RequestParam String role) {
//        return service.getByRole(role);
//    }
//
//    @GetMapping("/filter/state")
//    public List<Employee> getByState(@RequestParam String state) {
//        return service.getByState(state);
//    }
//
//    // Sorting
//    @GetMapping("/sort/experience/asc")
//    public List<Employee> sortByExperienceAsc() {
//        return service.sortByExperienceAsc();
//    }
//
//    @GetMapping("/sort/experience/desc")
//    public List<Employee> sortByExperienceDesc() {
//        return service.sortByExperienceDesc();
//    }
//
//    @GetMapping("/sort/name/asc")
//    public List<Employee> sortByNameAsc() {
//        return service.sortByNameAsc();
//    }
}

