package com.oops.polymorphisim.override;

public class Upi extends Payment {
	@Override
	public void doPay(){
		System.out.println("Upi.doPay()");
	}

}
