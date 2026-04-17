package com.recursion;

public class Factorial {
	
	public static int factorial(int i)
	{
		if(i<0)
			return -1;
		else if(i == 0 || i == 1)
			return 1;
		return i*factorial(i-1);
		
	}
	
	public static int factorialIteration(int num)
	{
		if(num < 0)
			return -1;
		int fact = 1;
		for(int i=1;i<=num;i++)
		{
			fact = fact * i;
		}
		return fact;
	}
	public static void main(String args[])
	{
		System.out.println(factorial(5));
		System.out.println(factorialIteration(10));
	}

}
