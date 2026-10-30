package com.oops.constructor;

public class Manager extends Employee {
	
	private String department;
	
	public Manager(String name,String dept) {
		super(name);
		this.department=dept;
	}
	
	public String getDepartment() {
		return department;
	}

}
