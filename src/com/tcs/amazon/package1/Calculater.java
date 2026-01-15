package com.tcs.amazon.package1;

public class Calculater {
	public static void add(int n1,int n2) {
		System.out.println(n1+n2);
	}
	public int add(int n1,int n2, int n3){
		return n1+n2+n3;
	}
	
	public static void add(double n1,double n2) {
		
		System.out.println(n1+n2);
		
	}
	
	
	public static void main(String[] args) {
		add(5,6);
		Calculater c=new Calculater();
		c.add(44, 55, 44);
		System.out.println(c.add(44, 55, 44));
		add(10.2,30.8);
	}

}
