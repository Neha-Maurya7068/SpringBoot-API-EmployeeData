package com.appwars.tanya.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.appwars.tanya.employee.MyEmployee;

@Repository
public class MyRepository {

   private List<MyEmployee> employees = new ArrayList<>();	
	public MyEmployee createEmployee(MyEmployee employee){
		employees.add(employee);
		System.out.println(employees);
		return employee;
	}
	public List<MyEmployee> getAllEmployee() {
		
		return employees;
	}

}
