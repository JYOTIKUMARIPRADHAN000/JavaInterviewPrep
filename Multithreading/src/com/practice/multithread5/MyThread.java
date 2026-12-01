package com.practice.multithread5;

public class MyThread  implements Runnable{
	
	@Override
    public void run() {

        System.out.println(
            "Started: " +
            Thread.currentThread().getName()
        );

        try {
            Thread.sleep(2000);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            System.out.println("Thread interrupted");
            return;
        }

        System.out.println(
            "Completed: " +
            Thread.currentThread().getName()
        );
    }

}
