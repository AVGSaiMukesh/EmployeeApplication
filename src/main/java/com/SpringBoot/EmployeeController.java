package com.SpringBoot;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	// Dependency injection of EmployeeService
	final EmployeeService employeeservice;

	EmployeeController(EmployeeService employeeservice) {
		this.employeeservice = employeeservice;
	}
	
	@GetMapping("/GetallEmployees")
	public List<Employee> getAllEmployees() {
		return employeeservice.getallemployees();
	}
	@GetMapping("/GetEmpById")
	public Employee getEmployeeById(@RequestParam("id") int id) {
		return employeeservice.getempbyid(id);
	}
	
	@PostMapping("/save")
	public Employee saveEmployee(@RequestBody Employee employee) {
	    return employeeservice.saveEmployee(employee);
	}
	@PutMapping("/update")
	public Employee updateEmployee(@RequestBody Employee employee) {
	    return employeeservice.updateEmployee(employee);
	}
	@DeleteMapping("/delete")
	public String deleteEmployee(@RequestParam int id) {
	    return employeeservice.deleteEmployee(id);
	}
}
