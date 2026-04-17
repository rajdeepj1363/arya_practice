package com.recursion;

public class Gcd {

	public static int gcd(int num1, int num2)
	{
		if(num1 < 0 || num2 < 0)
			return -1;
		if(num2 == 0)
			return num1;
		return gcd(num2, num1%num2);// 4 
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(gcd(48,18));
	}

}
