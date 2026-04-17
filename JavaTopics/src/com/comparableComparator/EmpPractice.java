package com.comparableComparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class EmployeeSP implements Comparable<EmployeeSP>
{
	private String name;
	private int id;
	private double salary;
	
	public EmployeeSP(String nm, int id, double sal)
	{
		this.name = nm;
		this.id = id;
		this.salary = sal;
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
		return "EmployeeSP [name=" + name + ", id=" + id + ", salary=" + salary + "]";
	}
	
	public int compareTo(EmployeeSP e) // Compare on the basis of Salary
	{
		return (int)Double.compare(e.salary, this.salary);
	}
	
	@Override
	public int hashCode() {
		final int prime = 120;
		int result = 356;
		result = prime * result + this.id;
		return result;
	}
	
	@Override
	public boolean equals(Object obj) {
		EmployeeSP emp = (EmployeeSP) obj;
		boolean same = true;
		
		if(!this.name.equals(emp.name) && this.id != emp.id)
			same = false;
		return same;
	}
	
}

class NameCompartor implements Comparator<EmployeeSP>
{
	public int compare(EmployeeSP e1, EmployeeSP e2)
	{
		return e1.getName().compareTo(e2.getName());
	}
}

class EmpIdComparator implements Comparator<EmployeeSP>
{
	public int compare(EmployeeSP e1, EmployeeSP e2)
	{
		return e2.getId() - e1.getId();
	}
}


public class EmpPractice{
	

	public static void main(String[] args) {
		
//		int[] numArr = new int[] {1,2,3,53,100};
//		Arrays.sort(numArr);
		
		EmployeeSP obj = new EmployeeSP("Brandon", 100, 100000);
		EmployeeSP obj1 = new EmployeeSP("Brandon", 100, 100000);
		ArrayList<EmployeeSP> empList = new ArrayList<>();
		empList.add(new EmployeeSP("Arya", 1, 10000));
		empList.add(new EmployeeSP("Rajdeep", 2, 2000));
		empList.add(new EmployeeSP("Bishwajeet", 3, 30000));
		empList.add(new EmployeeSP("Yash", 4, 100000));
		empList.add(new EmployeeSP("Manjali", 5, 50000));
		
		Collections.sort(empList);
		
		for(EmployeeSP emp : empList)
		{
			System.out.println(emp);
		}
		
		Collections.sort(empList, new NameCompartor());
		System.out.println("\n -------------- NAME COMPARISION --------------\n\n");
		for(EmployeeSP emp : empList)
		{
			System.out.println(emp);
		}
		
		Collections.sort(empList, new EmpIdComparator());
		System.out.println("\n -------------- ID COMPARISION --------------\n\n");
		for(EmployeeSP emp : empList)
		{
			System.out.println(emp);
		}
		System.out.println("\n\n");
		System.out.println(obj.hashCode());
		System.out.println(obj1.hashCode());
		
		System.out.println(obj.equals(obj1));
		
		String s1 = "Rajdeep";
		String s2 = "Rajdeep";
		
		System.out.println(s1.equals(s2));
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
	}

}
