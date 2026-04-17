package com.recursion;

public class SumOfDigits {

	public static int sumOfDigit(int num)
	{
		if(num == 0 || num < 0)
			return 0;
		return num%10 + sumOfDigit(num/10);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(sumOfDigit(-99));
	}

}
