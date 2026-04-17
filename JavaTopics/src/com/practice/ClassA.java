package com.practice;

public class ClassA {
	
	static {
		System.out.println("Hello");
	}
	
	public void display()
	{
		System.out.println("Hello from A");
	}
	
	class ClassB
	{
		public void display()
		{
			System.out.println("Hello from B");
		}
	}
	public static void main(String[] args) {
//		ClassA obj = new ClassA();
//		ClassB obj1 = obj.new ClassB();
//		obj1.display();

	}

}
