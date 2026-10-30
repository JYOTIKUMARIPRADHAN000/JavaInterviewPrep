package com.oops.constructor;

public class Driver {

	public static void main(String[] args) {
		Database db=new Database();
		Database db2=new Database("prod","prodDB","prod@123");
	}
}
