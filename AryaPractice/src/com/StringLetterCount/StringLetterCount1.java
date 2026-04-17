package com.StringLetterCount;

public class StringLetterCount1 {

	public static void main(String[] args) {
		
		// ASCII Implementation
		
		String str = "HelloWorld"; // n sized length
		int[] arr = new int[128]; // N sized array
		
		for(int i=0;i<str.length();i++) // O(n)
		{
			int ascii = (int) str.charAt(i);
			arr[ascii] = arr[ascii] + 1;
		}
		
		for(int i=0;i < arr.length;i++) // O(N)
		{
			if(arr[i] != 0)
			System.out.println((char)i + " : "+arr[i]);
		}
				

	}

}
