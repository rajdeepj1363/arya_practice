package com.practice;

public interface EmptyInterface {
	static int display()
	{
		System.out.println("Hello from static method");
		return 5;
	}
	default int returnValue()
	{
		return 10;
	}
	static int display1()
	{
		System.out.println("Hello from static method");
		return 5;
	}
	default int returnValue1()
	{
		return 10;
	}
	static int display2()
	{
		System.out.println("Hello from static method");
		return 5;
	}
	default int returnValue2()
	{
		return 10;
	}
	
	public default void myDisplay()
	{
		System.out.println("From interface");
	}
	
}
