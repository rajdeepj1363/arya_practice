package com.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MyPractice2 {
	
	private int id;

	public static void isPalindrome(int num)
	{
		//121
		int temp = num; // Storing for backup 121
		int result = 0; // To store operation result
		int base = 0; // To store unit place number
		while(temp > 0)
		{
			base = temp % 10; 
			result = base +  result * 10; // 1 + 0*10 = 1; 2 + 1*10 = 12; 1 + 12*10 = 120 + 1 = 121
			temp = temp / 10; 
			
			// First - Get the unit place number
			// Second - Unit place number is added with result * 10
			// Third - Remove the unit place number from actual number by dividing with 10
			// Fourth - Loop
		}
		if(result == num) 
			System.out.println(num +" is a Palindrome!");
//		else
//			System.out.println(temp +" is not a Palindrome!");
	}
	
	public static void isNeonNumber(int num)
	{
		// Neon number is that number whose square's numbers when added up become same num (square root of num)
		// 9
		int square = num * num; // 9 * 9 = 81 
		int sum = 0;
		int unit = 0;
		while(square > 0)
		{
			unit = square % 10; // 1 ; 8
			sum = sum + unit; // 1 // 9
			square = square / 10; // 8 // 0
		}
		if(num == sum)
			System.out.println(num+ " is a neon number");
//		else
//			System.out.println(num+ " is not a neon number");
	}
	
	public static void printFibonacci(int maxNum) //10
	{
		//int[] nums = new int[maxNum];
		ArrayList<Integer> nums = new ArrayList<>();
		
		for(int i=0; i < maxNum ;i++)
		{
			if(i==0)
			{
				//nums[i] = 0;
				nums.add(i, 0);
			}
			else if(i==1)
			{
				//nums[i] = 1;
				nums.add(i, 1);
			}
			else
			{
				//nums[i] = nums[i-1] + nums[i-2];
				nums.add(i, nums.get(i-1) + nums.get(i-2));
			}	
		}
//		System.out.println(Arrays.toString(nums));
		System.out.println(nums);
	}
	
	public static int recursiveFibo(int maxNum) //2 // 0
	{
		if(maxNum == 0)
			return 0;
		if(maxNum == 1)
			return 1;
		else
			return recursiveFibo(maxNum-1)+recursiveFibo(maxNum-2);  
		// rf(4)[rf(3)+rf(2)] + rf(3)[rf(2)[rf(1)+rf(0)] + rf(1) {1}]
		// rf(4)[rf(3)+rf(2)] + rf(3)[rf(2){1} + rf(1) {1}]
		// rf(4)[rf(3)+rf(2)] + rf(3){2}
		// rf(4)[rf(3)[rf(2)+rf(1)] + rf(2)[rf(1) + rf(0)] ] + 2
		// rf(4)[rf(3)[rf(2)[rf(1)+rf(0)] + rf(1){1}] + rf(2){1}] + 2
		// rf(4)[rf(3){1+1} + 1] + 2
		// rf(4)[3+2] {5}
	}
	
	public static void main(String[] args) {
		
		List<Integer> arr = Arrays.asList(1,2,3,4,5);
//		
//		Collections.sort(arr, Collections.reverseOrder());
//		
//		System.out.println(arr);
//		
//		arr.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
		
		System.out.println("----- Stream REDUCE operation -------");
		List<String> strList = Arrays.asList("Red", "Yellow", "pink", "Blue");
		System.out.println(strList.stream().reduce("Color: ",(acc,elem)-> acc.concat(elem)+" "));	
		
		
		System.out.println(arr.stream().reduce(0,(acc,elem)->acc+elem));
		
		System.out.println("----- Collections SORTING -------");
		ArrayList<Integer> hs = new ArrayList<Integer>(Arrays.asList(1,10,20,25,2,4));
		
		System.out.println(hs);
		
		// Collections sorting
		Collections.sort(hs); // -- sort
		Collections.sort(hs, Collections.reverseOrder()); // -- Reverse sort
		
		System.out.println(hs);
		
		
		System.out.println("----- Array SORTING -------");
		int[] array = new int[]{2,1,100,50,30};
		
		System.out.println(Arrays.toString(array));
		// Array sorting
		Arrays.sort(array); // sort
		
		System.out.println(Arrays.toString(array));
		
		// Palindrome
		
		System.out.println("------------ Palindrome ----------");
		for(int i=1;i<= 100;i++)
		isPalindrome(i);
		
		System.out.println("------------ Neon ----------");
		for(int i=1;i<= 100;i++)
		isNeonNumber(i);
		
		// Fibonacci Series
		
		System.out.println("------- FIBONACCI SERIES -------");
		
		printFibonacci(10);
	
		// Recursive Fibo
	
		System.out.println("-------- RECURSIVE FIBONACCI -----");
		for(int i=0;i<10;i++)
		{
			System.out.print(recursiveFibo(i)+" ");
			
		}
	} 

}
