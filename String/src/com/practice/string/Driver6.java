package com.practice.string;

public class Driver6 {
	
	
	    public static void main(String[] args) {
	        Parent obj = new Child();
	        obj.show();
	    
	}
}

class Parent {
    public void show() {
        System.out.println("Parent");
    }
}

class Child extends Parent {
    public void show() {
        System.out.println("Child");
    }
}


