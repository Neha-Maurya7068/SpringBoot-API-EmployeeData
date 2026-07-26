package com.appwars.tanya.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.appwars.tanya.employee.MyEmployee;
import com.appwars.tanya.repository.MyRepository;

@Service
public class EmployeeService {
	
	private MyRepository employeeRepository = new MyRepository();
	
	public MyEmployee createEmployee(MyEmployee employee) {
		System.out.println("Service called Employee created");
		
		 MyEmployee savedEmployee = (MyEmployee) employeeRepository.createEmployee(employee);
		return savedEmployee;
	}

	public List<MyEmployee> getAllEmployees() {
		
		List<MyEmployee> employees = employeeRepository.getAllEmployee();
		
		return employees;
	}

}
