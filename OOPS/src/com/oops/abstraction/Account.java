package com.oops.abstraction;

public abstract class Account {
	
	private double balance;
	
	public Account(double _balance) {
		this.balance=_balance;
	}
	
	public abstract void calculateInterest();
	
	public double getBalance() {
		return balance;
	}

}
