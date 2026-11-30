package com.practice.multithread;

public class Worker extends Thread {
	Task task;

	public Worker(Task _task) {
		this.task = _task;
	}

	@Override
	public void run() {
		task.printNumber();
	}
}
