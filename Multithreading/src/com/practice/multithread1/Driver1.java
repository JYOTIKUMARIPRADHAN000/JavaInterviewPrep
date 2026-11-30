package com.practice.multithread1;

public class Driver1 {
	public static void main(String[] args) throws InterruptedException {
		MyClass t1 = new MyClass();
		MyClass t2 = new MyClass();
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		t1.printNum();
		
		t1.printEvenNum();
		
		System.out.println("the main method called... ");
		
		
	}
}
