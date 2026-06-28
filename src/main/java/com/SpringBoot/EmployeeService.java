package com.SpringBoot;

import java.util.List;


import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
	
	final EmployeeRepo employeerepo;

	EmployeeService(EmployeeRepo employeerepo) {
		this.employeerepo = employeerepo;
	}
	
	public List<Employee> getallemployees(){
		return employeerepo.findAll();
	}
	public Employee getempbyid(int  id) {
		// optional entity has been used in that we have else options
		return employeerepo.findById(id).orElse(null);
	}
	
	public Employee saveEmployee(Employee employee) {
	    return employeerepo.save(employee);
	}

	public Employee updateEmployee(Employee employee) {
	    return employeerepo.save(employee);
	}

	public String deleteEmployee(int id) {
	    employeerepo.deleteById(id);
	    return "Employee Deleted";
	}
}
