package com.inheritance;

import java.io.FileWriter;
import java.io.IOException;

import com.inheritance.ParentClass;

class TopClass
{
	protected int id = 10;
	protected String name = "Rajdeep";
	static int number = 100;
	
	public TopClass() {}
	public TopClass(int id, String name) {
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
	
	public void display()
	{
		System.out.println("Parent");
	}
}
public class ChildClass extends TopClass {

	private double salary = 1000;
	private String address = "home";

	public ChildClass(int id, String name) {
		super(id, name);
	}

	public ChildClass() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "ChildClass [salary=" + salary + ", address=" + address + ", id=" + this.getId() + ", name="
				+ this.getName() + "]";
	}
	
	public void display()
	{
		System.out.println("Child");
	}
	
	public void display1()
	{
		System.out.println("Child2");
	}
	
	public static void main(String args[]) throws IOException {
		
		TopClass obj1 = new ChildClass();

		ChildClass obj = new ChildClass();
		System.out.println(obj);
		
		try(FileWriter fw = new FileWriter("D:/xyz.txt"))
		{
			fw.write("Rajdeep is going to ace it tomorrow!!!");
		}
		finally
		{
			System.out.println("Hahha");
		}
		
		obj.display();
	}

}
