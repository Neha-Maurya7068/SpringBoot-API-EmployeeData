package com.appwars.tanya.employee;

public class MyEmployee {
	
	private long id;
	private String name;
	private String dob;
	private String designation;
	private double salary;
	private String city;
	private String gender;
	private String company;
	private String locality;
	
	public MyEmployee() {
	
	}

	public MyEmployee(long id, String name, String dob, String designation, double salary, String city, String gender,
			String company, String locality) {
		super();
		this.id = id;
		this.name = name;
		this.dob = dob;
		this.designation = designation;
		this.salary = salary;
		this.city = city;
		this.gender = gender;
		this.company = company;
		this.locality = locality;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getLocality() {
		return locality;
	}

	public void setLocality(String locality) {
		this.locality = locality;
	}

	@Override
	public String toString() {
		return "MyEmployee [id=" + id + ", name=" + name + ", dob=" + dob + ", designation=" + designation + ", salary="
				+ salary + ", city=" + city + ", gender=" + gender + ", company=" + company + ", locality=" + locality
				+ "]";
	}
	
	
	

}
