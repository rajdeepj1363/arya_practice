package com.designPatterns.builderDesignPatter;

public class Employee
{
	private int id;
	private String name;
	
	public Employee()
	{}
	public Employee(EmployeeBuilder builder) {
		super();
		this.id = builder.id;
		this.name = builder.name;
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
		return "Employee [id=" + id + ", name=" + name + "]";
	}



	public class EmployeeBuilder
	{
		private int id;
		private String name;
		
		
		public int getId() {
			return id;
		}

		public EmployeeBuilder setId(int id) {
			this.id = id;
			return this;
		}

		public String getName() {
			return name;
		}

		public EmployeeBuilder setName(String name) {
			this.name = name;
			return this;
		}
		
		public Employee build()
		{
			return new Employee(this);
		}
	}
	
	public static void main(String[] args)
	{
//		EmployeeBuilder emp = new Employee().new EmployeeBuilder(); Object creation for non static inner class
	}
}