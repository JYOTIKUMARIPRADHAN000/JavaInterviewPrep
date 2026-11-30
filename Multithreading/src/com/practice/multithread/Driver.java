package com.practice.multithread;

public class Driver  {
	public static void main(String[] args) {
		Task task = new Task();
		
		Worker worker = new Worker(task);
		worker.setName("PN01");
		
		worker.start();
	}
	

}
