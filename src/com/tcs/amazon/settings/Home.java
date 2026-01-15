package com.tcs.amazon.settings;


public class Home {
	// static variable
	static int a;
	// non static variable
	String s;
	
	/* void return type */
	// public static method no argument 
	public static void m1() {
		System.out.println("Hello");
		
	}
	// private static method no argument
//	private static void m2() {
//		
//	}
	// protected static method no argument
	protected static void m3() {
		System.out.println("Arbaj");
		
	}
	// default static method no argument
	static void m4() {
		System.out.println("Nothing");
		
	}
	
	// public static method parameterized 
	public static void m5(int a,int b) {
		int sum =a+b;
		System.out.println(sum);
		
		
	}
	// private static method parameterized
//	private static void m6(byte b) {
//		System.out.println("hello");
//	}
	// protected static method parameterized
	// protected static void m7(short s,short s1) {
		// int  sum = s+s1;
		//System.out.println(sum);
		
	//  }
	// default static method parameterized
	static void m8(long l) {
		
	}
	
	/* primitive return type */
	// public static method no argument 
	public static int intValue() {

		return 3;
	}
	// private static method no argument
//	private static byte byteValue() {
//		
//		return 2;
//	}
	// protected static method no argument
	protected static short shortValue() {
		
		return 45; 
	}
	
	// default static method no argument
	static char charValue() {
		
		return 'A';
	}
	
	
	// public static method parameterized
	public static float floatValue(float f1,float f2) {
		float mult=f1*f2;
		System.out.println(mult);
		
		return 2.0f;
	}
	// private static method parameterized
//	private static double doubleValue(double d1,double d2) {
//		double mult=d1*d2;
//		System.out.println(mult);
//		return 2.33;
//	}
	// protected static method parameterized
	protected static long longValue(long l1,long l2) {
		
		return 2425l;
		
	}
	// default static method parameterized
	static boolean booleanValue(boolean b1) {
		
		return true;
	}
	
	/*  non primitive return type */
	// public static method no argument
	public static String m9() {
		
		return "a";
	}
	// private static method no argument
//	private static String m10() {
//		
//		return null;
//	}
	// protected static method no argument
	protected static String m11() {
		
		return "A";
	}
	// default static method no argument
	static Home m12() {
		
		Home h=new Home();
		return h;
	}
	
	// public static method parameterized 
	// private static method parameterized
	// protected static method parameterized
	// default static method parameterized
	
	
	
	/* void return type */
	// public non static method no argument 
	// private non static method no argument
	// protected non static method no argument
	// default non static method no argument
	
	
	// public non static method parameterized 
	// private non static method parameterized
	// protected non static method parameterized
	// default non static method parameterized
	
	
	
	/* primitive return type */
	// public non static method no argument 
	// private non static method no argument
	// protected non static method no argument
	// default non static method no argument
	
	
	// public non static method parameterized 
	// private non static method parameterized
	// protected non static method parameterized
	// default non static method parameterized
	
	
	/*  non primitive return type */
	// public non static method no argument 
	// private non static method no argument
	// protected non static method no argument
	// default non static method no argument
	
	
	// public non static method parameterized 
	// private non static method parameterized
	// protected non static method parameterized
	// default non static method parameterized
	
	public static void main(String [] args) {
		
		System.out.println("Hello");
	
	}
	
	
	
}
