package com.practice.multithread4;

public class MyThread implements Runnable {
	int count =0;
	
@Override
public void run() {
	System.out.println("the run method;;;");
	count++;
	System.out.println("count : " +count +" by thread "+ Thread.currentThread().getName());
}
}
