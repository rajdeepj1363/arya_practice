package com;

public class Employee {
	
	private int id;
	private String name;
	
	public Employee() {
		
	}
	
	
	public Employee(int id, String name) {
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
		return "Employee [id=" + id + ", name=" + name + "]";
	}



	public class EmployeeBuilder {
		private int id;
		private String name;
		
		public EmployeeBuilder() {
			
		}
		
		public EmployeeBuilder(int id, String name) {
			this.id = id;
			this.name = name;
		}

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
		
		public Employee build() {
			return new Employee(this.id, this.name);
		}
		
	}
	
	public static void main(String[] args) {
		Employee e = new Employee().new EmployeeBuilder().setId(1).setName("Arya").build();
		System.out.println(e);
	}
	
}
