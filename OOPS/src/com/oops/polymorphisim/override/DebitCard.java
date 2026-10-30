package com.oops.polymorphisim.override;

public class DebitCard extends Payment {
	
	@Override
	public void doPay(){
		System.out.println("DebitCard.doPay()");
	}

}
