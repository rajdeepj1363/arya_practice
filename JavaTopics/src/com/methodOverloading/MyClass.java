package com.methodOverloading;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Abc {
	
	public int a = 12;
	
}
public class MyClass {

	public float add(int a, float b)
	{
		System.out.println("FLOAT"+ (a+b));
		return a+b;
	}
	
	public int add(int a, int b)
	{
		System.out.println("INT");
		return a+b;
	}
	
	public float add(float a, float b)
	{
		System.out.println("INT");
		String s = String.valueOf(a+b);
		return Float.parseFloat(s);
	}
	
	public double add(float a, double b)
	{
		System.out.println("INT");
		String s = String.valueOf(a+b);
		return Double.parseDouble(s);
	}
	
	public double add(double a, float b)
	{
		System.out.println("INT");
		String s = String.valueOf(a+b);
		return Double.parseDouble(s);
	}
	
	public static void main(String[] args) {
		
//		MyClass obj = new MyClass();
//		obj.add(1,2f);
//		Abc abc = new Abc();
//		System.out.println(abc.a);
		
		Integer[] arr = new Integer[3];
		arr[0] = 1;
		arr[1] = 2;
		arr[2] = 3;
		String s = "";
		
		List<Integer> list = Arrays.asList(arr);
		System.out.println(list.get(0));
//		for(int i=0;i<arr.length;i++)
//	        s = s+ Integer.toString(arr[i]);
//		Integer.parse
//		
//		System.out.println(s.substring(0, 2));
		

	}

}
