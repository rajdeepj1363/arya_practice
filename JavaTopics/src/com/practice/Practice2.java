package com.practice;

public class Practice2 {

	public static void main(String[] args) {
		
		String a = "abc"; //String Pool constant
		String z = "xyz"; //String Pool constant
		String b = new String("abc"); //Heap
		String c = "abc";
		
		StringBuilder a1 = new StringBuilder("abc");
		StringBuilder a2 = new StringBuilder("abc");
		
		System.out.println(a == b); // false
		System.out.println(a == c); // true
		System.out.println(a1 == a2); //false
		System.out.println(a1.equals(a2)); //true
		
		
	}

}
