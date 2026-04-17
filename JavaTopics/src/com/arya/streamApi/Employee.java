package com.arya.streamApi;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class Employee {
	
	private int empId;
	private String empName;
	private String empGender;
	private double empSal;
	private String empAdd;
	
	static HashMap<Integer, Employee> myMap = new HashMap<Integer, Employee>();

	public Employee(int empId, String empName, String empGender, double empSal, String empAdd) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empGender = empGender;
		this.empSal = empSal;
		this.empAdd = empAdd;
	}
	
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empGender=" + empGender + ", empSal=" + empSal
				+ ", empAdd=" + empAdd + "]";
	}
	
	public void display() {
		System.out.println("Employee [empId=" + empId + ", empName=" + empName + ", empGender=" + empGender + ", empSal=" + empSal
				+ ", empAdd=" + empAdd + "]");
	}

	public Employee salaryInc(double incrementAmt)
	{
		this.empSal += incrementAmt;
		return this;
	}
	
	public static boolean checkEmployee(Employee emp)
	{
		myMap.put(emp.empId, emp);
		return true;
	}
	public static void main(String[] args) {
		
		Employee emp1 = new Employee(101, "Rajdeep", "MALE", 2000, "Hyderabad");
		Employee emp2 = new Employee(102, "Arya", "FEMALE", 10000, "Bhagalpur");
		Employee emp3 = new Employee(101, "Yash", "MALE", 1000, "Odisha");
		Employee emp4 = new Employee(103, "Suneeta", "FEMALE", 6000, "Delhi");
		Employee emp5 = new Employee(104, "Ram", "MALE", 3000, "Mehboobnagar");
		
		List<Employee> empList =  Arrays.asList(emp1, emp2, emp3, emp4, emp5);
		
		empList.forEach(emp -> System.out.println(emp));
		
		//Stream 
		
		//Salary Increment of 10000
		
//		for(int i=0; i<empList.size();i++) // Traditional way
//		{
//			empList.get(i).empSal += 10000;
//		}
		
		
		System.out.println("------------POST INCREMENT MAP IMPLEMENTATION------------");
		empList.stream().map(emp -> emp.salaryInc(10000)).collect(Collectors.toList()).forEach(emp -> System.out.println(emp));
		
		System.out.println("------------METHOD REFERENCING------------");
		empList.stream().map(emp -> emp.salaryInc(20000)).collect(Collectors.toList()).forEach(Employee::display);
		
		
		System.out.println("------------POST FILTER IMPLEMENTATION------------");
		
		// Filter out FEMALE candidates
		empList.stream().filter(emp -> emp.empGender.equalsIgnoreCase("FEMALE")).collect(Collectors.toList()).forEach(Employee::display);
		
		
		// Filter duplicate Emp ID
		
		System.out.println("-------------- POST DUPLICATE FILTER USING HASHMAP------------");
		empList.stream().filter(emp -> myMap.containsKey(emp.empId) ? false : checkEmployee(emp)).collect(Collectors.toList()).forEach(Employee::display);
		
		System.out.println("-------------- POST DUPLICATE FILTER USING HASHSET------------");
		HashSet<Integer> empIdSet = new HashSet<>();		
		empList.stream().filter(emp -> empIdSet.add(emp.empId)).collect(Collectors.toList()).forEach(Employee::display);
	}

}
