package com.streamApi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class March08_Practice {
	
	public static void main(String[] args) {
		
//		Convert this anonymous class into lambda expression
		Runnable r = new Runnable() {
		    @Override
		    public void run() {
		        System.out.println("Running thread");
		    }
		};
		
		Runnable r1 = ()->System.out.println("Running thread");
		r.run();
		r1.run();
		
		
		//Sort a list of employees by salary using lambda.
		List<Employee> employees;
		//employees.sort((e1,e2) -> Double.compare(e1.getSalary(), e2.getSalary()));
		
		//Write a lambda to filter even numbers from a list.
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6);
		System.out.println(numbers.stream().filter(n->n%2 == 0).collect(Collectors.toList()));
		
		//Use lambda to calculate square of numbers.
		List<Integer> num = Arrays.asList(1,2,3,4,5);
		System.out.println(num.stream().map(n->n*n).collect(Collectors.toList()));
		
		//Find duplicate elements in a list.
		List<Integer> list = Arrays.asList(1,2,3,4,2,5,3,6,120);
		HashSet<Integer> set = new HashSet<Integer>();
		System.out.println(list.stream().distinct().toList());
		System.out.println(list.stream().filter(x->set.add(x)).toList());
		
		//Find unique elements from list.
		System.out.println(list.stream().distinct().collect(Collectors.toList()));
		
		//Find maximum number in list.
		System.out.println(list.stream().max(Comparator.comparingInt(Integer::intValue)).get());
		
		//Find sum of all numbers in list.
		System.out.println(list.stream().reduce((x, acc) -> x + acc).get());
		
		//Count numbers greater than 10.
		System.out.println(list.stream().filter(n->n>10).count());
		
		//Convert list of integers to comma separated string.
		//System.out.println(list.stream().map(String::valueOf).reduce("", (x, acc) -> x + acc + ","));
		System.out.println(list.stream().map(String::valueOf).collect(Collectors.joining(",")));
		
		//Convert list of strings to uppercase.
		List<String> names = Arrays.asList("raj", "amit", "sneha");
		
		//Filter names starting with A.
		System.out.println(list.stream().filter(n->n>10).count());
		
		//Flatten nested list.
		List<List<Integer>> nums = Arrays.asList(
		    Arrays.asList(1,2),
		    Arrays.asList(3,4),
		    Arrays.asList(5,6)
		);
		
		System.out.println(nums.stream().flatMap(x -> x.stream()).toList());
		
		//Get first 3 highest numbers from list.
		list.stream().sorted(Comparator.comparingInt(Integer::intValue).reversed()).limit(3).forEach(System.out::println);
		
		//Skip first 5 elements and return remaining.
		System.out.println(list.stream().skip(5).toList());
		
		
		
		
		
	}

}
