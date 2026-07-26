package com.appwars.tanya.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.appwars.tanya.employee.MyEmployee;
import com.appwars.tanya.service.EmployeeService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("api/employee")
public class EmployeeController {
	
	private EmployeeService employeeService = new EmployeeService();
	
	@PostMapping("/create")

	public MyEmployee createEmployee(@RequestBody MyEmployee employee){	
		
		MyEmployee createdEmployee = employeeService.createEmployee(employee);
		
//		System.out.println("Hello");
//		System.out.println("Hello1");
//		System.out.println("Hello2");
//		System.out.println("Hello3");
        

		return createdEmployee;

	}@GetMapping("/employees")
	public List<MyEmployee> getEmployees(){
		List<MyEmployee> employees = employeeService.getAllEmployees();
		return employees;
	}
	

}
