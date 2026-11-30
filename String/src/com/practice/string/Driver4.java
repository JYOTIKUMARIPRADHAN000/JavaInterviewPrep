package com.practice.string;

public class Driver4 extends Thread {
	public static void main(String[] args) throws InterruptedException {
		StringBuffer sb = new StringBuffer("Hello");

		Thread t1 = new Thread(() -> {
		    sb.append(" Java");
		});

		Thread t2 = new Thread(() -> {
		    sb.append(" World");
		});

		t1.start();
		t2.start();
		
		 t1.join();
	        t2.join();
		
		System.out.println(sb);
	}

}
