package com.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TestClass {

	int id;
	String name;
	
	
	public TestClass(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	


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


	


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + id;
		result = prime * result + ((name == null) ? 0 : name.hashCode());
		return result;
	}




	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TestClass other = (TestClass) obj;
		if (id != other.id)
			return false;
		if (name == null) {
			if (other.name != null)
				return false;
		} else if (!name.equals(other.name))
			return false;
		return true;
	}




	@Override
	public String toString() {
		return "TestClass [id=" + id + ", name=" + name + "]";
	}




	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> myList = Arrays.asList(1,2,3,4,1,3);
		
		TestClass t1 = new TestClass(101, "Rajdeep");
		TestClass t2 = new TestClass(101, "Rajdeep");
		TestClass t3 = new TestClass(102, "Rajdeep");
		
		List<TestClass> l2 = Arrays.asList(t1,t2);
		
		System.out.println(myList.stream().distinct().collect(Collectors.toList()));
		
		System.out.println(l2.stream().distinct().collect(Collectors.toList()));
		
		
	}

}
