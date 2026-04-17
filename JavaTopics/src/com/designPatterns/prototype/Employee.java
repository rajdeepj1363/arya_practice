package com.designPatterns.prototype;

public class Employee implements Prototype{

	private int empid; // {get;set;}
	private String name;
	
	public Employee(int id, String name)
	{
		this.empid = id;
		this.name = name;
	}
	
	public Employee(Employee obj)
	{
		System.out.println("using second constructor");
		this.empid = obj.getEmpid();
		this.name = obj.getName();
	}
	
	
	public int getEmpid() {
		return empid;
	}

	public void setEmpid(int empid) {
		this.empid = empid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public Prototype getClone() {
		// TODO Auto-generated method stub
		return new Employee(this);
	}

	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", name=" + name + "]";
	}
	
	
	
	
}
