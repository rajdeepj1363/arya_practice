package com.comparableComparator;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Employee {

	private String name;
	private int id;
	private double salary;
	
	public Employee() {}
	
	public Employee(String name, int id, double salary) {
		super();
		this.name = name;
		this.id = id;
		this.salary = salary;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	@Override
	public String toString() {
		return "Employee [name=" + name + ", id=" + id + ", salary=" + salary + "]";
	}

	public static void main(String[] args)
	{
		Employee e1 = new Employee("Rajdeep", 101, 10000);
		Employee e2 = new Employee("Kanhaiya", 103, 6000);
		Employee e3 = new Employee("Suresh", 104, 80000);
		Employee e4 = new Employee("Kevin", 110, 40000);
		
		List<Employee> empList = Arrays.asList(e1,e2,e3,e4);
		
		
		System.out.println(empList.stream().sorted(new SortByEmpId()).collect(Collectors.groupingBy((emp)->emp.getId())));
		System.out.println(empList.toArray()[0]);
		
		empList.sort(new SortByEmpSalary()); //empList.sort(new SortByEmpName()); empList.sort(new SortByEmpId());
		
		System.out.println(empList);
		
		
		// practice
		
		List<Integer> numList = Arrays.asList(1,2,3,4,5);
		
		System.out.println(numList.stream().reduce(0,(num,acc)->num+acc));
	}
	
	
}
