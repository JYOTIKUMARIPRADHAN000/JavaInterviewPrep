package com.practice.multithread3;

public class MyThread extends Thread{
	public static int count=0;
	
	@Override
	public void run() {
		count++;
		System.out.println("count : "+ count+ " by "+Thread.currentThread().getName());
		
	}

}
