package com.oops.encap;

public class Account {

	private String name;
	
	private int balance;
	
	

	public Account(String name, int balance) {
		super();
		this.name = name;
		this.balance = balance;
	}
	
	public void widhdraw(int _amount) {
		if(_amount<balance) {
			balance-=_amount;
		}else {
			System.out.println("Insufficient Balance!!!");
		}
	}
	
	public void deposit(int _amount) {
		if(_amount>0) {
			balance+=_amount;
		}else {
			System.out.println("invalid amount!!!");
		}
	}

	public String getName() {
		return name;
	}

	public int getBalance() {
		return balance;
	}

	
	
	
}
