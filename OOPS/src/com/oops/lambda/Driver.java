package com.oops.lambda;

public class Driver {

	public static void main(String[] args) {
		ICalculator calculator=new CalculatorImpl();
		
		System.out.println(calculator.add(5, 5));
	}

}
