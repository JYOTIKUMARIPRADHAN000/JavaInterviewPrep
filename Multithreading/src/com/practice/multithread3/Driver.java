package com.practice.multithread3;
//2 thread of 2 obj .. aceesed the static variable
public class Driver {

	public static void main(String[] args) {
		
		MyThread t1 = new MyThread();
		MyThread t2 = new MyThread();
		
		t1.start();
		t2.start();
		System.out.println("main ended");
		
	}

}
