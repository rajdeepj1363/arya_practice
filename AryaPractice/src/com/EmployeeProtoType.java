package com;

public class EmployeeProtoType implements Prototype{
	
	private int id;
	private String name;
	
	public EmployeeProtoType() {
		
	}
	
	

	public EmployeeProtoType(int id, String name) {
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
	public String toString() {
		return "EmployeeProtoType [id=" + id + ", name=" + name + "]";
	}



	@Override
	public Prototype getClone() {
		return new EmployeeProtoType(this.id, this.name);
		
	}


	public static void main(String[] args) {
		
		EmployeeProtoType obj1 = new EmployeeProtoType(1,"Arya");
		EmployeeProtoType obj2 = (EmployeeProtoType) obj1.getClone();
		
		System.out.println(obj1);
		System.out.println(obj2);

	}
	
	

}
