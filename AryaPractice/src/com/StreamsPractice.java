package com;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamsPractice {
	
	int id;
	String name;
	String department;
	
	
	
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getDepartment() {
		return department;
	}


	public void setDepartment(String department) {
		this.department = department;
	}


	public StreamsPractice(int id, String name, String department) {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
	}


	@Override
	public String toString() {
		return "StreamsPractice [id=" + id + ", name=" + name + ", department=" + department + "]";
	}
	
//	public static StreamsPractice multiplyByTwo(StreamsPractice s)
//	{
//		s.id = s.id * 2;
//		return s;
//	}


	public static void main(String[] args) {
		
		StreamsPractice sp1 = new StreamsPractice(1, "Arya", "IT");
		StreamsPractice sp2 = new StreamsPractice(2, "Rajdeep", "HR");
		StreamsPractice sp3 = new StreamsPractice(1, "Ram", "IT");
		StreamsPractice sp4 = new StreamsPractice(1, "Murali", "Sales");
		StreamsPractice sp5 = new StreamsPractice(5, "Sneha", "HR");
		StreamsPractice sp6 = new StreamsPractice(3, "Ayush", "HR");
		StreamsPractice sp7 = new StreamsPractice(6, "Mohan", "Sales");
		
		List<StreamsPractice> streamList = Arrays.asList(sp1, sp2, sp3, sp4, sp5, sp6, sp7);
		
		HashSet<Integer> set = new HashSet<Integer>();
		
		//streamList.stream().forEach(x -> System.out.println(x));
		
		//streamList.stream().filter(x -> set.add(x.id)).collect(Collectors.toList()).forEach(x -> System.out.println(x));
		
//		streamList.stream().map(x -> {
//			x.id = x.id * 2;
//			return x;
//		}).forEach(System.out::println);
//		
//		streamList.stream().map(x -> {
//			x.name = x.name.concat(Integer.toString(x.id));
//			//x.name = x.name+x.id;
//			return x;
//		}).forEach(System.out::println);
		
		//streamList.stream().collect(Collectors.groupingBy(x -> x.department)).entrySet().forEach(System.out::println);
		
		//streamList.stream().sorted(Comparator.comparingInt(StreamsPractice::getId).reversed()).forEach(System.out::println);
		
		//streamList.stream().sorted(Comparator.comparingInt(StreamsPractice::getId)).sorted(Comparator.comparing(StreamsPractice::getName)).forEach(System.out::println);
		
//		streamList.stream().filter(x -> set.add(x.id)).map(x -> {
//			x.id = x.id*2;
//			return x;
//		}).forEach(System.out::println);
		
//		List<String> str = Arrays.asList("Red","blue","yellow","green","red");
//		str.stream().filter(x -> !x.equalsIgnoreCase("red")).forEach(System.out::println);
		
//		List<Integer> intList = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
//		intList.stream().filter(x -> !(x%3 == 0)).forEach(System.out::println);
		
		streamList.stream().collect(Collectors.toMap(StreamsPractice::getId, Function.identity(), (existing, incoming) -> existing)).entrySet().forEach(System.out::println);;
		
		/*
		 * String s1 = "red"; String s2 = "yellow"; System.out.println(s1.equals(s2));
		 * System.out.println(s1.equals("red")); System.out.println(s2.getClass());
		 * System.out.println("red".getClass());
		 */
		
		
	}
	

}
