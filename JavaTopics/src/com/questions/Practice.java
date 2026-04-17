package com.questions;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;

public class Practice {

	public static void main(String[] args) {
		List<Integer> numList = Arrays.asList(1,2,3,4,5,6,7,8,9);
		
		System.out.println(numList.stream().filter(num -> num % 2 == 0).reduce(0,(acc, num) -> acc+num));
		
		LinkedList<Integer> llist = new LinkedList<>();
		
		llist.add(1);
		llist.add(2);
		llist.add(3);
		llist.add(4);
		llist.add(5);
		
		Collections.sort(llist, Collections.reverseOrder());
		System.out.println(llist);
		
		LinkedHashSet<Integer> hs = new LinkedHashSet<Integer>();
		hs.add(1);
		hs.add(2);
		hs.add(3);
		hs.add(4);
		hs.add(5);
		
		hs
//		Collections.sort(hs,Collections.reverseOrder());
		System.out.println(hs);
	
		
	}

}
