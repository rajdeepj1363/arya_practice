package com.superKeyword;

enum Color {
	
	RED,
	BLACK,
	GREEN
}
class ParentClass
{
	 int a = 20;
	 
	 ParentClass()
	 {
		 System.out.println("Hello from parent class");
	 }
	 
	 ParentClass(String msg)
	 {
		 System.out.println(msg);
	 }
	 
	 void myFunc()
	 {
		 System.out.println("Parent's function");
	 }
}
public class MyClass extends ParentClass{
	
	int a = 30;
	
	MyClass()
	{
		super();
//		super("Hello from second parent's constructor"); //we cannot go two levels up
		
	}
	void myFunc()
	{
		System.out.println(a);
		System.out.println(super.a); //accessing parent's local var
		super.myFunc();
	}
	public static void main(String[] args) {
		
		MyClass obj = new MyClass();
		obj.myFunc();
		
		for(Color col : Color.values())
		{
			System.out.println(col);
		}
	}

}
