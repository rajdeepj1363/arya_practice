package com.stringConstant;

public class MyClass {

	
	public static void main(String[] args) {
		
		String a = "abc";
		String b = "abc";
		
		System.out.println(a);
		b = a.concat(b);
		System.out.println(a+" "+b);
		

	}

}
