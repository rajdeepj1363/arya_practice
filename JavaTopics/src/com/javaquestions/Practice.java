package com.javaquestions;

import java.util.Arrays;
import java.util.List;

public class Practice {

	public static void main(String[] args) {
		
		// Reverse a string
		
		String name = "Arya Bharti";
		
		String result = "";
		
		for(int i=name.length()-1;i>=0;i--) // 10;
		{
			result = result.concat(Character.toString(name.charAt(i))); // "" + "A" = "A"
		}
		
		System.out.println(result);
		
		StringBuilder sb = new StringBuilder(name);
		System.out.println(sb.reverse());
		
		// Swap two integers
		
		int a = 10;
		int b = 20;
		int c = 0;
		
		System.out.println("Before swap: a = "+a+" b = "+b);
		c = b; //20
		b = a; //10 
		a = c; //20
		System.out.println("After swap: a = "+a+" b = "+b);
		
		// Swap without third variable
		
		int A = 10;
		int B = 20;
		
		System.out.println("Before swap: A = "+A+" B = "+B);
		A = A+B; //30;
		B = A-B; //10
		A = A-B; //20
		
		System.out.println("After swap: A = "+A+" B = "+B);

		
		// Check if vowel is present in string
		
		String city = "Kolhapur";
		List<Character> vowels = Arrays.asList('a','e','i','o','u');
		city = city.toLowerCase();
		for(int i=0;i<city.length();i++)
		{
			if(vowels.contains(city.charAt(i)))
			{
				System.out.println("City contains vowels!");
				break;
			}
		}
		
		String nums = "12345";
		
		System.out.println(city.matches(".*[aeiou]*."));
		
		// check if num is prime number or not
		
		int num = 1117;
				
		for(int i=1; i<= num/2; i++) 
		{
			if(i == 1)
				continue;
			else if(num % i == 0)
			{
				System.out.println(num+" is non prime");
				num = -1;
				break;
			}	
		}
		if(num != -1)
			System.out.println(num+" is a prime number");
		
		
		// Check if list contains odd/even numbers;
		
		List<Integer> numList = Arrays.asList(2,9,4,6,8,7); // 6
		boolean odd = false;
		
//		for(int i : numList)
//		{
//			if(i % 2 != 0)
//			{
//				odd = true;
//				break;
//			}
//			
//		}
//		
		for(int i=0;i<numList.size() && odd == false;i++)
		{
			if(numList.get(i) % 2 != 0)
			{
				odd = true;
			}
			System.out.println(i);
		}
		
		System.out.println(odd?"Odd":"Even"); // (Condition) ? true : false
		
		
	}

}
