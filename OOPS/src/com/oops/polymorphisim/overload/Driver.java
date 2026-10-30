package com.oops.polymorphisim.overload;

public class Driver {

	public static void main(String[] args) {
		Registration user1 = new Registration();
		user1.doRegd("5547887");
		user1.doRegd("8976679954", 889977);
		user1.doRegd("hari", 765674);
		user1.doRegd("rubi", "rubi@gmail.com");

	}

}
