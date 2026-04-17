package com.java8;

public class MainClass2 {
	
	static int id;
	
	static {
		System.out.println("Hello");
	}
	static {
		id = 2;
	}
	public static void main(String[] args)
	{
		try
		{
			System.out.print("Hello");
		}
		finally
		{
			System.out.print("World");
		}
	}
}
