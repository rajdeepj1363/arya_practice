package com.inheritance;

public class ParentClass {
	public int id = 10;
	public String name = "Rajdeep";
	
	public ParentClass() {}
	public ParentClass(int id, String name) {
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
	
	
}
