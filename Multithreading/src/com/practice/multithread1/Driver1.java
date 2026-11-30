package com.practice.multithread1;
// 2 object 2 thread .. accessing the instance variables of respectve obj.. so both prints 1, 1 2,2 ... not like thread 1 =1, thread2=2
public class Driver1 {
	public static void main(String[] args) throws InterruptedException {
		MyClass t1 = new MyClass();
		MyClass t2 = new MyClass();
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		t1.printNum();
		
		t1.printEvenNum();
		
		System.out.println("the main method called... ");
		
		
	}
}
