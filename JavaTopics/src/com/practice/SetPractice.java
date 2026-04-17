package com.practice;
import java.util.Set;
import java.util.HashSet;
import java.util.Iterator;

public class SetPractice {

	public static void main(String[] args) {
		
		Set<Integer> mySet = new HashSet<>();
		
		//ADD
		
		mySet.add(1);
		mySet.add(3);
		mySet.add(2);
		mySet.add(2);
		
		
		//CHECK VALUE PRESENT 
		
		mySet.contains(2); // true or false
		
		// ITERATOR
		
		Iterator it = mySet.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
	}

}
