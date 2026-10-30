package com.oops.encap;

public class Driver1 {

	public static void main(String[] args) {
		Account acc=new Account("Mihir", 5000);
		
		acc.widhdraw(7000);
		acc.deposit(-400);
		
		System.out.println(acc.getBalance());
		
		System.out.println(acc.getName());
		

	}

}


//output
//Insufficient Balance!!!
//invalid amount!!!
//5000
//Mihir