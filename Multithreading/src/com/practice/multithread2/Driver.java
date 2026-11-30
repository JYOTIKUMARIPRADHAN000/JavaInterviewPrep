package com.practice.multithread2;

public class Driver {

	public static void main(String[] args) {
		MyThread t1 = new MyThread();
		Thread t2 = new Thread(t1);
		t1.start();
		t2.start();

		System.out.println("main method end..");

	}

}
