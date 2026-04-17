package com.myPackage;

public class ParentClass {
	
	public int data1 = 10;
	public String name ="parent";
	
	public ParentClass() {
		System.out.println("hahah");
	}
	public ParentClass(int data1, String name) {
		super();
		this.data1 = data1;
		this.name = name;
	}

	public String display() {
		return "ParentClass [data1=" + this.data1 + ", name=" + this.name + "]";
	}
	
	
	
}
