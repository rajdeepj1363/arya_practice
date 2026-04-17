package com.streampractice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Employee {
	
	int empId;
	String empName;
	String empGender;
	double empSalary;
	String empCity;
	
	public Employee(int empId, String empName, String empGender, double empSalary, String empCity) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empGender = empGender;
		this.empSalary = empSalary;
		this.empCity = empCity;
		
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empGender=" + empGender + ", empSalary="
				+ empSalary + ", empCity=" + empCity + "]";
	}
	
	

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmpGender() {
		return empGender;
	}

	public void setEmpGender(String empGender) {
		this.empGender = empGender;
	}

	public double getEmpSalary() {
		return empSalary;
	}

	public void setEmpSalary(double empSalary) {
		this.empSalary = empSalary;
	}

	public String getEmpCity() {
		return empCity;
	}

	public void setEmpCity(String empCity) {
		this.empCity = empCity;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee e1 = new Employee(101, "Rajdeep Jadhav", "MALE", 10000, "Kolhapur");
		Employee e2 = new Employee(102, "Arya Bharti", "FEMALE", 600000, "kolhapur");
		Employee e3 = new Employee(103, "Sanjay", "MALE", 50000, "VIZAG");
		Employee e4 = new Employee(104, "Aboli", "FEMALE", 80000, "Ratnagiri");
		Employee e5 = new Employee(105, "Sayali", "FEMALE", 70000, "pune");
		Employee e6 = new Employee(106, "Saideep", "MALE", 70000, "saDOLI");
		Employee e7 = new Employee(105, "Sayali", "FEMALE", 70000, "pune");
		Employee e8 = new Employee(106, "Saideep", "MALE", 70000, "saDOLI");
		Employee e9 = new Employee(107, "John", "female", 34000, "keralA");
		Employee e10 = new Employee(108, "Jacqueline", "Male", 56000, "new york");
		
		List<Employee> empList = Arrays.asList(e1,e2,e3,e4,e5,e6,e7,e8,e9,e10);
		
		// IN ANY OF BELOW QUES, DONT MODIFY THE LIST, ONLY PRINT
		
		// Sort the list of employee in ascending order on the basis of salary
		System.out.println("--------Q1--------");
		empList.stream().sorted(Comparator.comparingDouble(Employee::getEmpSalary)).forEach(System.out::println);
		
		
		// Remove duplicates from the list of employee with unique key as empId
		
		System.out.println("--------Q2--------");
		HashSet<Integer> set = new HashSet<>();
		empList.stream().filter(x -> set.add(x.getEmpId())).forEach(System.out::println);
		
		// Only print 'Male' employees from the list of employees
		
    	System.out.println("--------Q3--------");
//		empList.stream().map(x-> {
//			x.empGender = x.empGender.toUpperCase(); 
//		//x.setEmpGender(x.getEmpGender().toLowerCase());
//		return x;
//		}).collect(Collectors.groupingBy(Employee::getEmpGender)).get("MALE").forEach(System.out::println);
		
		
//		empList.stream().map(x-> {
//			x.empGender = x.empGender.toUpperCase(); 
//		//x.setEmpGender(x.getEmpGender().toLowerCase());
//		return x;
//		}).filter(x->x.getEmpGender().equals("MALE")).forEach(System.out::println);
		
		// Print highest salary employee from the list of employees;
		
		
		System.out.println("--------Q4--------");
		Optional<Employee> max = empList.stream().max(Comparator.comparingDouble(Employee::getEmpSalary));
		System.out.println(max);
		
		//Convert the employee city to uppercase and print the output
		
		
//		System.out.println("--------Q5--------");
//		empList.stream().map(x -> {
//        x.setEmpCity(x.getEmpCity().toUpperCase());
//        return x;
//		}).forEach(System.out::println);
		
		// Seperate out Female and Male employee 
		
		System.out.println("--------Q6--------");
		Map<String, List<Employee>> map = empList.stream().map(x-> {
			x.setEmpGender(x.getEmpGender().toUpperCase());
			return x;
		}).collect(Collectors.groupingBy(Employee::getEmpGender));
		System.out.println(map.get("MALE"));
		System.out.println(map.get("FEMALE"));
		
		// Find if any employee stays in 'new york' without using filter
		
		System.out.println("--------Q7--------");
		System.out.println(empList.stream().anyMatch(x->x.getEmpCity().equalsIgnoreCase("new york")));
		
		// Find the min salaried employee
		
		System.out.println("--------Q8--------");
		System.out.println(empList.stream().min(Comparator.comparingDouble(Employee::getEmpSalary)));
		System.out.println(empList.stream().sorted(Comparator.comparing(Employee::getEmpSalary)).findFirst());
		
		// Convert the list of employees into a Map where key is employee id and value is employee object,
		//any duplicate entry should be ignored and existing entry should be kept
		
		System.out.println("--------Q9--------");
		empList.stream().collect(Collectors.toMap(Employee::getEmpId, Function.identity(), (existing,replacing)->existing)).
		entrySet().forEach(System.out::println);
		
		// select only female employees, convert their names to uppercase and then sort on the basis of salary in descending
		
		System.out.println("--------Q10--------");
		empList.stream().filter(x->x.getEmpGender().equalsIgnoreCase("FEMALE")).map(x-> {
			x.setEmpName(x.getEmpName().toUpperCase());
			return x;
		}).sorted(Comparator.comparing(Employee::getEmpSalary).reversed()).forEach(System.out::println);
	}

}
