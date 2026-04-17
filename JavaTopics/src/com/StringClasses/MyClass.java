package com.StringClasses;

public class MyClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a = "abc";
		String b = "abc";
		String c = new String("abc");
		
		System.out.println(a==b);
		System.out.println(a==c);

		StringBuffer str = new StringBuffer("mystring"); 
		StringBuilder str1 = new StringBuilder("mystring"); //Thread unsafe
		str.append("bc");
		System.out.println(str.toString());
		
	}

}
