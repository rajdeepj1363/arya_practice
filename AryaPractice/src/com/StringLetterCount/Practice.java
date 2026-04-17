package com.StringLetterCount;

import java.util.HashMap;

public class Practice {

	public static void main(String[] args) {
		
		String str = "Arya Bharti123321**";
		HashMap<Character,Integer> map = new HashMap<>();
		
		for(int i = 0; i<str.length(); i++) {
			if(map.containsKey(str.charAt(i))) {
				map.put(str.charAt(i), map.get(str.charAt(i))+1);
			} else {
				map.put(str.charAt(i), 1);
			}
		}
		System.out.println(map);
		
		
		//2nd method
		
		String str1 = "Do Something";
		
	}

}
