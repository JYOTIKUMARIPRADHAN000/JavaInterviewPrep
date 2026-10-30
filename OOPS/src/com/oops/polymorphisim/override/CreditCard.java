package com.oops.polymorphisim.override;

public class CreditCard  extends Payment{
	
	@Override
	public void doPay(){
		System.out.println("CreditCard.doPay()");
	}

}
