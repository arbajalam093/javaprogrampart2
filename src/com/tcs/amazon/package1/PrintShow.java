package com.tcs.amazon.package1;

public class PrintShow {
	public static void show() {
		System.out.println("Hello");
	}
	
	public static void show(String name) {
		System.out.println(name);
	}
	public static void show(int age) {
		System.out.println(age);
	}
	
	public static void main(String[] args) {
		show();
		show("Arbaj");
		show(22);
	}

}
