package com.oops.abstraction;

public class SavingAccount extends Account {

	private double intresetRate;
	
	public SavingAccount(double balance,double iR) {
		super(balance);
		this.intresetRate=iR;
	}
	
	@Override
	public void calculateInterest() {
		System.out.println("SavingAccount.calculateInterest()");
	}
	
	public double getInterestRate() {
		return intresetRate;
	}
}
