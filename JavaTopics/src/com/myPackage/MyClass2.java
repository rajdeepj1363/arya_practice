package com.myPackage;

import com.myPackage.MyClass;

public class MyClass2 {
	
	
	public static void main(String args[])
	{
		MyClass.abc();
//		MyClass.abc1(); Cannot be called as abc1 is private and can be only accessible inside the class
		MyClass.abc2();
	}
}
