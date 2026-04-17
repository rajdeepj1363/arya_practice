package com.designPatterns.builderDesignPatter;


public class MainClass {

	public static void main(String[] args) {
		Employee emp = new Employee().new EmployeeBuilder().setId(10).setName("Rajdeep").build();
		System.out.println(emp.toString());

	}

}
