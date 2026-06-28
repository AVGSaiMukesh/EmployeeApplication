package com.SpringBoot;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee, Integer>{

	//Spring automatically gives methods like: save()findById()findAll()deleteById(),count(),without writing code.
}
