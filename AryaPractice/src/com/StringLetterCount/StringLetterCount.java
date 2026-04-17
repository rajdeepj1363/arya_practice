package com.StringLetterCount;

import java.util.HashMap;

public class StringLetterCount {

	public static void main(String[] args) {
		
		//HashMap Implementation
		
		String str = "HelloWorld"; // n sized string
		//str = str.toLowerCase(); //helloworld
		
		HashMap<Character, Integer> hm = new HashMap<>();
		
		for(int i=0; i<str.length(); i++) // O(n)
		{
			char ch = str.charAt(i);
			if(hm.containsKey(ch))
				hm.put(ch, hm.get(ch)+1); // h : 2 + 1,  h : 3
			else
				hm.put(ch, 1);
			
		}
		System.out.println(hm);
	}
	
	
	

}
