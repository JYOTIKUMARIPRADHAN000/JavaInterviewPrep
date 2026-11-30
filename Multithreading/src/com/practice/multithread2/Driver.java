package com.practice.multithread2;
//multiple thread of a same obj... so 2 thread accesing the same variable
public class Driver {

	public static void main(String[] args) {
		MyThread t1 = new MyThread();
		Thread t2 = new Thread(t1);
		t1.start();
		t2.start();

		System.out.println("main method end..");

	}

}
