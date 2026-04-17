package com.streamApi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;


/** 
 * THIS CLASS IS USED FOR IMPLEMENTING USE CASES OF STREAM API IN JAVA 8
 */
public class MyClass implements Comparator {

	public String name;
	public String gender;
	public int empId;
	
	
	public MyClass(String name, String gender, int id) {
		super();
		this.name = name;
		this.gender = gender;
		this.empId = id;
	}

	
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getGender() {
		return gender;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}

	

	
	public int getEmpId() {
		return empId;
	}


	public void setEmpId(int empId) {
		this.empId = empId;
	}

	

	@Override
	public String toString() {
		return "MyClass [name=" + name + ", gender=" + gender + ", empId=" + empId + "]";
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + empId;
		result = prime * result + ((gender == null) ? 0 : gender.hashCode());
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
		MyClass other = (MyClass) obj;
		if (empId != other.empId)
			return false;
		if (gender == null) {
			if (other.gender != null)
				return false;
		} else if (!gender.equals(other.gender))
			return false;
		if (name == null) {
			if (other.name != null)
				return false;
		} else if (!name.equals(other.name))
			return false;
		return true;
	}


	@Override
	public int compare(Object o1, Object o2) {
		MyClass obj1 = (MyClass)o1;
		MyClass obj2 = (MyClass)o2;
		
		if(obj1.getEmpId() == obj2.getEmpId() && obj1.getName().equals(obj2.getName()) && obj1.getGender().equals(obj2.getGender()))
		{
			return 0;
		}
		else
			return 1;

	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MyClass emp1 = new MyClass("Rajdeep", "male",101);
		MyClass emp3 = new MyClass("Arya", "female",102);
		MyClass emp2 = new MyClass("Kanhaiya", "male",103);
		MyClass emp4 = new MyClass("Kanhaiya", "male",103);
		List<MyClass> empList = Arrays.asList(emp1,emp2,emp3, emp4);
		final List<String> arr = new ArrayList<>();
		final List<String> finalList = new ArrayList<>();
		final List<String> list = Arrays.asList("Red","Blue","White","Red","Gold");
		List<Integer> numList = Arrays.asList(24,1,5,2,99, 44, 5);
		arr.forEach(System.out::println);
		Map<Integer, String> emp = new HashMap<>();
		emp.put(1,"Rajdeep");
		emp.put(2,"Suresh");
		emp.put(2,"Raina");
		emp.keySet().forEach(System.out::println);
		Stream<String> arrStream = arr.stream();
		
		Map<String,Integer> mp = new HashMap<String, Integer>();
		
		// Stream examples :
		
		System.out.println();
		
		
		System.out.println(list.stream().collect(Collectors.groupingBy(item->item,Collectors.counting())));
		
		System.out.println(list.stream().reduce("",(item,acc)->item+acc));
		
		System.out.println(empList.stream().collect(Collectors.groupingBy(MyClass::getGender)));
		
		System.out.println(empList.stream().collect(Collectors.toMap(MyClass::getEmpId, Function.identity(),(existing,replacing)->replacing)));
		
		System.out.println(empList.stream().sorted(Comparator.comparingInt(MyClass::getEmpId)).sorted(Comparator.comparing(MyClass::getName).reversed())
				.collect(Collectors.toList()));
		
		
		
		System.out.println(empList.stream().sorted(Comparator.comparing(MyClass::getGender)).toList());
		
		System.out.println(empList.stream().collect(Collectors.minBy(Comparator.comparingInt(MyClass::getEmpId))));

		System.out.println(list.stream().collect(Collectors.toMap(Function.identity(),String::length, (existing, replacing)->existing)));
		
		System.out.println(numList.stream().min(Comparator.comparing(Function.identity())).get());
		
		System.out.println(numList.stream().collect(Collectors.toSet()));
		
	
		System.out.println(empList.parallelStream().sorted(Comparator.comparing(MyClass::getName)).collect(Collectors.toMap(MyClass::getEmpId, Function.identity(), (existing, replacing)->existing)));
		
		System.out.println(empList.stream().max(Comparator.comparingInt(MyClass::getEmpId)));
	}


	

}
