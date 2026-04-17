package com.streamApi;

import java.util.ArrayList;
import java.util.List;

public class ReverseWord {

	public static void main(String[] args) {
		
		String sent = "Java programming Hello world Arya Rajdeep Mad People";
//		List<String> words = new ArrayList<String>();
//		
//		sent = sent.trim();
//		String word = "";
//		for(int i=0;i<sent.length();i++)
//		{
//			if(sent.charAt(i) == ' ') // Java 
//			{
//				words.add(word);
//				word = "";
//			}
//			else
//			{
//				word = word.concat(Character.toString(sent.charAt(i)));
//			}
//		}
//		words.add(word);
//		
//		for(int i = words.size() - 1; i >= 0; i--)
//		{
//			System.out.print(words.get(i)+" ");
//		}
//		
//		String sent = "Java programming Hello world Arya Rajdeep Mad People";
		
		for(int i = sent.length()-1 ; i>=0 ; i--)
		{
			System.out.print(sent.charAt(i));
		}
		
		System.out.println();
		
		StringBuilder reversedWord = new StringBuilder("");
		String reversedSent = "";
		for(int i = sent.length()-1; i>=0 ; i--)
		{
			if(sent.charAt(i) == ' ')
			{
				reversedSent += reversedWord.reverse().toString() + " "; 
				reversedWord = new StringBuilder("");
			}
			else
				reversedWord.append(Character.toString(sent.charAt(i)));
			
			if(i == 0)
				reversedSent += reversedWord.reverse().toString() + " "; 
			
		}
		
		System.out.println(reversedSent);
		
		
	}

}
