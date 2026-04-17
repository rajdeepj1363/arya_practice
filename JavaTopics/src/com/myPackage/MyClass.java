package com.myPackage;

public class MyClass {
	
	protected static int xyz = 123;
	
	public static void abc()
	{
		System.out.println("Hello from abc");
	}
	
	private static void abc1()
	{
		System.out.println("Hello from abc1");
	}
	
	protected static void abc2()
	{
		System.out.println("Hello from abc2");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		abc();
		abc1();
		abc2();
		
		MyClass obj = new MyClass();
		MyClass obj1 = new MyClass();
		
		System.out.println(obj.xyz);
		obj.xyz = 200;
		System.out.println(obj1.xyz);
		System.out.println(xyz);
		
	}

}

