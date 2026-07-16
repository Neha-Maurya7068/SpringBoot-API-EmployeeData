package com.appwars.tanya.service;

import org.springframework.stereotype.Service;

import com.appwars.tanya.employee.MyEmployee;

@Service
public class EmployeeService {
	
	public MyEmployee createEmployee(MyEmployee employee) {
		System.out.println("Service called Employee created");
		return employee;
	}

}
