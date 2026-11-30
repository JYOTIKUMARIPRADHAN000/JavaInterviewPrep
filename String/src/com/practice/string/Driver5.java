package com.practice.string;

public class Driver5 {
public static void main(String[] args) {
	//String s1 = new String("Python");
	String s1 = "Python";

	String s2 = s1.intern();

	System.out.println(s1 == s2);
}
}
