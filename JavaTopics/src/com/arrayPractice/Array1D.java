package com.arrayPractice;

import java.util.Arrays;

public class Array1D {

	public static void main(String[] args) {
		
		// Integer array 
		
		int[] intArr = new int[5]; // Normal Declaration; [0, 0, 0, 0, 0]
		int[] intArr2 = new int[] {1,2,3,4,5}; // Initializing with values [1,2,3,4,5]
		
		// String array 
		
		String[] strArr = new String[5]; // Normal declaration; ["Red","Yellow","White","Green","Blue"]
		String[] strArr2 = new String[] {"Red","Yellow","White","Green","Blue"};
		
		// character array
		
		char[] charArr = new char[5]; //Normal declaration; ['a','b','c','d','e'];
		char[] charArr2 = new char[] {'a','b','c','d','e'};
		
		// Similarly for float, byte, double etc
		
		Integer[] intArr3 = new Integer[5]; // Normal declaration using wrapper classes
		Integer[] intArr4 = new Integer[] {1,2,3,4,5}; // Normal declaration using wrapper classes
		
		System.out.println(intArr2[1]);
		
		System.out.println(intArr4[1]);
		
		System.out.println(strArr2[1].equals("Yellow")); // takes the method of the array datatype, for primitive arrays there wont be much functions
		
		System.out.println(Arrays.toString(intArr2)); // One way of printing using Arrays.tostring
		
		// Below is more traditional way to print the contents of 1D array
		
		for(int i=0;i<intArr2.length;i++)
		{
			System.out.print(intArr2[i] + " ");
		}
		
		
		/*  5
		 *  1  2  -2  -5  0  --> [1], [2], [-2], [-5], [0] = 2
		 * 					---> [1,2] , [2,-2], [-2,-5], [-5,0] = 1 + 1  + 2 = 4
		 * 
		 * 
		 * 
		 * 
		 */
	}

}
