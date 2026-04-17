package com.streamApi;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

class Employee implements Comparable<Employee>
{
	private int empId;
	private String name;
	private double salary;
	private String gender;
	
	
	public Employee(int empId, String name, double salary, String gender) {
		super();
		this.empId = empId;
		this.name = name;
		this.salary = salary;
		this.gender = gender;
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", name=" + name + ", salary=" + salary + ", gender=" + gender + "]";
	}
	@Override
	public int compareTo(Employee o) {
		return (int) (o.getSalary()-this.getSalary());
	}
		
}


public class PracticeClass {

	public static void main(String[] args) {
		
		Employee e1 = new Employee(100, "Rajdeep", 10000, "male");
		Employee e2 = new Employee(101, "Kunal", 2000, "male");
		Employee e3 = new Employee(103, "Karan", 45000,"female");
		Employee e4 = new Employee(102, "Yash", 90000,"female");
		Employee e5 = new Employee(105, "Sai", 60000,"male");
		
		List<Integer> list1 = Arrays.asList(1,100,200,12,50);
		list1.stream().filter(x -> x<50).sorted().forEach(System.out::println);
		List<Employee> empList = Arrays.asList(e1,e2,e3,e4,e5);
		List<Employee> empList2 = Arrays.asList(e1,e2);
		List<Employee> empList3 = Arrays.asList(e1,e2,e3);
		
		List<Integer> arr = Arrays.asList(1,6,7,3,9);
		System.out.println(arr.stream().max(Comparator.comparingInt(Integer::intValue)).get());
		
		List<List<Employee>> list = Arrays.asList(empList,empList2,empList3);
		Collections.sort(empList, new GenderSort());
		System.out.println(empList);
		
		System.out.println(list.stream().flatMap((l)->l.stream()).collect(Collectors.toList()).size());
		
		System.out.println(empList.stream().sorted(Comparator.comparingDouble(Employee::getSalary)).skip(0).findFirst());
		
		System.out.println(empList.stream().filter((e)->e.getEmpId()<104).collect(Collectors.toList()));
		
		System.out.println(empList.stream().collect(Collectors.groupingBy(Employee::getGender)));
		
		System.out.println(empList.stream().collect(Collectors.toMap(Employee::getEmpId, Function.identity(), (existing,replacing)->existing)));

	}

}
