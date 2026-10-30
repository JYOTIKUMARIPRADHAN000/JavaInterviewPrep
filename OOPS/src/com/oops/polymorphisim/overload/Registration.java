package com.oops.polymorphisim.overload;



public class Registration {

	public void doRegd(String adhhaar) {
		System.out.println("Registration.doRegd()");
	}
	
	public void doRegd(String mob, int otp) {
		System.out.println("Registration.doRegd()");
	}
	
	public void doRegd(String name, String email) {
		System.out.println("Registration.doRegd()");
	}
	
	public void doRegd(int otp, String pan) {
		System.out.println("Registration.doRegd()");
	}
}
