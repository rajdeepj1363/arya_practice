package com.practice;

import java.util.HashMap;

public class StringWordOccurrence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Java is a good Java language language";
		str = str.trim();
		System.out.println(str.length());
		
		HashMap<String, Integer> wordCount = new HashMap<>();
		
		String word = ""; //language
		for(int i=0;i<=str.length();i++)
		{
			if(i == str.length() || str.charAt(i) == ' ')
			{
				if(wordCount.containsKey(word))
				{
					wordCount.put(word, wordCount.get(word)+1);
				}
				else
				{
					wordCount.put(word, 1);
				}
				word = "";
			}
			else
			{
				word = word.concat(Character.toString(str.charAt(i))); // "" + J -> "J" + a -> "Ja" + v ....
			}
		}
		
		System.out.println(wordCount);

	}

}
