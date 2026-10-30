package com.oops.polymorphisim.override;

public class Driver {

	public static void main(String[] args) {
		PaymentProcessor pp = new PaymentProcessor();
		
		Payment dC=new DebitCard();
		Payment cC=new CreditCard();
		Payment upi=new Upi();
		
		//pp.processPayment(upi);
		//pp.processPayment(dC);
		pp.processPayment(cC);


	}

}
