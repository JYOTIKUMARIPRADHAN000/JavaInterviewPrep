package com.practice.collection;

import java.util.Objects;

public class Employee {
	public String name;
	public int balance;

	public String getName() {
		return name;
	}

	public int getBalance() {
		return balance;
	}

	public Employee(String name, int balance) {
		this.name = name;
		this.balance = balance;

	}

	@Override
	public int hashCode() {
		return Objects.hash(this.name, this.balance);
	}

	@Override
	public boolean equals(Object obj) {
		Employee emp = (Employee) obj;
		return this.name.equals(emp.name) && Integer.compare(this.balance, emp.getBalance()) == 0;

	}

}
