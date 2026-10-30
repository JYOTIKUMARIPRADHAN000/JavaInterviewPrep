package com.oops.inheritance;

public class Driver {

	public static void main(String[] args) {
		SavingAccount sa=new SavingAccount(10000, 8);
		
		System.out.println(sa.getBalance());
		
		System.out.println(sa.getInterestRate());

	}

}
