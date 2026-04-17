package com.constructorChaining;

public class MyClass {


	int a = 10;
	int b;
	
	MyClass()
	{
//		this(60) calling parameterized from default // Must be first statement in constructor
		this.a = 50;
		System.out.println("Hello");
	}
		
	MyClass(int b)
	{

		this(); //chains Non parameterized constructor with parameterized // Must be first statement in constructor
		this.b = b;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MyClass obj1 = new MyClass(20);
		System.out.println(obj1.a +" "+ obj1.b);
	}

}
