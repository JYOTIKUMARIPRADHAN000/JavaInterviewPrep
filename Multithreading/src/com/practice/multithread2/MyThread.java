package com.practice.multithread2;

public class MyThread extends Thread {
	int count = 0;

	@Override
	public void run() {
		System.out.println("the run method;;");
		count++;
		System.out.println("print count: " + count + " by " + Thread.currentThread().getName());

	}

}
