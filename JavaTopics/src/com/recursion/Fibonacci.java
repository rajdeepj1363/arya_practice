package com.recursion;

public class Fibonacci {

	public static int getFibo(int num)
	{
		if(num == 0 || num == 1)
			return num;
		return getFibo(num-1)+getFibo(num-2);
	}
	public static void main(String[] args) {
		System.out.println(getFibo(2));
	}

}
