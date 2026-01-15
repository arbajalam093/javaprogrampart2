package com.tcs.amazon.package1;

public class PrintArea {
	public static void area(int n1) {
		System.out.println(n1*n1);
		
	}
	
	public static void area(int l1,int b1) {
		System.out.println(l1*b1);
	}
	
	public static void main(String[] args) {
		area(5);
		area(5,4);
	}

}
