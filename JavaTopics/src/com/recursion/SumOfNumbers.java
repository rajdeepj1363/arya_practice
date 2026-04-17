package com.recursion;

import java.util.ArrayList;
import java.util.Arrays;

public class SumOfNumbers {
	public static ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(1,2,3,4,5,6));
	
	public static int getSum(int num)
	{
		if(num > nums.size()-1)
			return 0;
		return nums.get(num) +getSum(num+1);
	}
	public static void main(String[] args) {
		
		System.out.println(getSum(0));

	}

}
