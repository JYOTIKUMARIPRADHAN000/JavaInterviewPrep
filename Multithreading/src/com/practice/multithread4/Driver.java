package com.practice.multithread4;

public class Driver {

	public static void main(String[] args) {
		MyThread t1 = new MyThread();
		//MyThread tt1= new MyThread();
		Thread t2 = new Thread(t1);
		Thread t3 =new Thread(t1);
//		Thread t4 =new Thread(t2);
//		Thread t5 =new Thread(t2);
//		Thread t6 =new Thread(t2);
//		
		
		t2.start();
		t3.start();
//		t4.start();
//		t5.start();
//		t6.start();
		System.out.println("main method ended..");

	}

}
