package com.interfaces;

public interface TestInterface {

	public static void fn1()
	{
		System.out.println("Hello from interface");
	}
	public default void fn2()
	{
		System.out.println("Hello from interface");
	}
}
