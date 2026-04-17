package com.myPackage;

public class ChildClass extends ParentClass {

	public int data1 = 400;
	public String name ="child";
	
	public ChildClass() {}
	public ChildClass(int data1, String name) {
		this.data1 = data1;
		this.name = name;
	}
	
	public int add(int num)
	{
		return super.data1 +  this.data1;
	}
	@Override
	public String display() {
		return "ChildClass [data1=" + this.data1 + ", name=" + this.name + "]";
	}
	
	
	public static void main(String[] args)
	{
		ChildClass obj = new ChildClass();
		System.out.println(obj.display());
		System.out.println();
	}
	
	
}
