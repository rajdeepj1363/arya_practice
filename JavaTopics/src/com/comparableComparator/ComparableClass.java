package com.comparableComparator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class ComparableClass implements Comparable<ComparableClass>, Comparator<ComparableClass>{
	
	int empId;
	String name;
	int salary;
	
	public ComparableClass(int id, String nm, int sal) {
		// TODO Auto-generated constructor stub
		this.empId = id;
		this.name = nm;
		this.salary = sal;
	}
	@Override
	public int compareTo(ComparableClass o) {
		// TODO Auto-generated method stub
		if(this.salary > o.salary)
			return -1;
		else if(this.salary < o.salary)
			return 1;
		else
			return 0;
	}
	
	
	@Override
	public String toString() {
		return "ComparableClass [empId=" + empId + ", name=" + name + ", salary=" + salary + "]";
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ComparableClass obj1 = new ComparableClass(101,"Rajdeep",40000);
		ComparableClass obj2 = new ComparableClass(101,"John",10000);
		ComparableClass obj3 = new ComparableClass(101,"Karan",20000);
		ComparableClass obj4 = new ComparableClass(101,"Andrew",4000);
		
		ComparableClass[] list = new ComparableClass[4];
		list[0] = obj1;
		list[1] = obj2;
		list[2] = obj3;
		list[3] = obj4;
		
		Arrays.sort(list);
		
		for (ComparableClass comparableClass : list) {
			System.out.println(comparableClass.toString());
		}
		
	}
	@Override
	public int compare(ComparableClass o1, ComparableClass o2) {
		// TODO Auto-generated method stub
		return 0;
	}


}
