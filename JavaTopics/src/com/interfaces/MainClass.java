package com.interfaces;

public class MainClass implements TestInterface {

	
	public void fn2()
	{
		System.out.println("Hello from class");
	}
	public static void main(String[] args) {
		
//		MainClass obj = new MainClass();
//		TestInterface.fn1();
//		obj.fn2();
		
		String s1 = new String("abc");
		String s2 = new String("abc");
		
		System.out.println(s1 == s2);
		System.out.println(s1.equalsIgnoreCase(s2));
	}

}
