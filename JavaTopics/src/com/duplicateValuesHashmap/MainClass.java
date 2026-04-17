package com.duplicateValuesHashmap;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Set;
import java.util.stream.Collectors;

public class MainClass {
	
	int id;
	String name;
	
	public MainClass(int id,String name)
	{
		this.id = id;
		this.name = name;
	}
	
	
	@Override
	public String toString() {
		return "MainClass [id=" + id + ", name=" + name + "]";
	}


	public static void main(String[] args) {
		
		MainClass obj1 = new MainClass(1, "Rajdeep");
		MainClass obj2 = new MainClass(2, "Raj");
		MainClass obj3 = new MainClass(3, "Kunal");
		MainClass obj4 = new MainClass(2, "sagar");
		
		HashMap<Integer, MainClass> map = new HashMap<>();
		map.put(1,obj1);
		map.put(2,obj2);
		map.put(3,obj3);
		map.put(4,obj4);
		
		
		Set<Integer> idSet = new HashSet<>(); 
		
		
		
		map.entrySet().stream().filter((entry)-> idSet.add(entry.getValue().id)).forEach((entry)->{
			System.out.println("{"+entry.getKey()+", "+entry.getValue().toString()+"}");
		});
	}

}
