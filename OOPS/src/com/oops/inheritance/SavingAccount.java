package com.oops.inheritance;

public class SavingAccount  extends Account {
	
	private double interestRate;
	
	public SavingAccount(double balance,double interestRate) {
		super(balance);
		this.interestRate=interestRate;
	}
	
	public double getInterestRate() {
		return interestRate;
	}

}
