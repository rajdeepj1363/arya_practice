package com.myPackage2;

import com.myPackage.MyClass;

public class MyClass11 extends MyClass {
	
	private static int xyz = 200;
	
	public MyClass11() {
		this.xyz = super.xyz;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MyClass.abc(); //abc is public hence callable
		MyClass.abc2(); // protected method is callable if MyClass is child of MyClass11
		MyClass11 obj = new MyClass11();
		System.out.println(obj.xyz);
	}

}
