package com.practice;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ListPractice {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>(); 
		ArrayList<Integer> list2 = new ArrayList<Integer>(); 
		
		
		
		list2.add(1000);
		list2.add(200);
		list2.add(400);
		//ADD
		
		list.add(1);
		list.add(0, 2);
		
		//PRINT
		System.out.println(list);
		
		//GET
		System.out.println(list.get(1));
		
		//DELETE
		list.remove(0);
		System.out.println(list);
		
		//ITERATION
		
		Iterator it = list.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		list.addAll(list2);
		
		System.out.println(list);

		
		// Verifiy all elems from list2 are present in list
		System.out.println(list.containsAll(list2));
		
		// Delete/remove all elems in list
		list.clear();
		System.out.println("MyList: "+list);
		
		// Get count of entries in list
		System.out.println(list.size());
		
		// Get index of non existing elem
		System.out.println(list2.indexOf(400));
		
		
		//Convert list to primitive array
		Object[] myInt3 = list2.toArray();
		
		for(Object i : myInt3)
		{
			System.out.print(i + "\t");
		}
		
		//Sort list
		Collections.sort(list2);
		System.out.println(list2);
		
		//CONTAINS
		
		list.contains(200);
	}

}
