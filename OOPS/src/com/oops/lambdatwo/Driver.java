package com.oops.lambdatwo;

public class Driver {

	public static void main(String[] args) {
		ICalculator calculator = (a,b) -> a+b;
		
		calculator.add(5, 5);
		

	}

}
