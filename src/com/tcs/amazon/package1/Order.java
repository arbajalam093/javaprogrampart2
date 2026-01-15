package com.tcs.amazon.package1;
import com.tcs.amazon.package2.Payment;

public class Order {
	public static void main(String[] args) {
	
		System.out.println(Payment.amount ); // Access the static variable from other package
		Payment p=new Payment();             // Access the non- static variable from other package 
		System.out.println(p.amount1);
	}

}
