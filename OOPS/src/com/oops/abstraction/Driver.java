package com.oops.abstraction;

public class Driver {

	public static void main(String[] args) {
		SavingAccount sa= new  SavingAccount(1000,8);
		
		CurrentAccount ca= new CurrentAccount(2000);
		
		sa.calculateInterest();
		ca.calculateInterest();
	}

}
