package com.oops.constructor;

public class Database {
	private String userName;
	private String dbName;
	private String password;
	
	public Database() {
		this("test","dev","test@123");
		
	}
	
	public Database(String userName,String dbName,String password) {
		this.userName=userName;
		this.dbName=dbName;
		this.password=password;
		connectDB();
	}
	
	public void connectDB() {
		System.out.println("Connecting to Database "+dbName+" userName is "+userName);
	}

}
