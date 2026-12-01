package com.practice.multithread5;

public class Driver {

	public static void main(String[] args) {
		MyThread task = new MyThread();
		
		Thread t1 = new Thread(task,"Thread-1");
		Thread t2 = new Thread(task,"Thread-2");
		System.out.println("strtttt");
		System.out.println(t1.getState());
		System.out.println(t2.getState());
		
		t1.start();
		t2.start();
		try {
			System.out.println(Thread.currentThread().getName());
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("running");
		System.out.println(t1.getState());
		System.out.println(t2.getState());
		
		
		
		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("final");
		System.out.println(t1.getState());
		System.out.println(t2.getState());
		
		

	}

}
