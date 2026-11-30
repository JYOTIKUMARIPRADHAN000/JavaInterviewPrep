package com.practice.multithread1;

public class MyClass extends Thread {
	@Override
	public void run() {
		System.out.println("the my class thered is running ..");
		printNum();

	}

	public void printNum() {
		for (int i = 0; i < 10; i++) {
			System.out.println("  print num :   the number: " + i + " by thread : "+Thread.currentThread().getName());
		}
	}
	
	public void printEvenNum() {
		for (int i = 0; i < 10; i++) {
			if(i%2 == 0) {
				
			
			System.out.println("the number: " + i + "by thread : "+Thread.currentThread().getName());}
		}
	}
}
