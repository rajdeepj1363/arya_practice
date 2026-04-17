package com.designPatterns.prototype;

public class MainClass {

	public static void main(String[] args) {
		
//		long a = 2443532532532l;
//		int b = 24345235;
//		if(a > b)
//		{
//			System.out.println("haha");
//		}
		Employee emp1 = new Employee(1, "John");
		Employee emp2 = (Employee) emp1.getClone();
		
		System.out.println(emp1.toString());
		System.out.println(emp2.toString());
		
		System.out.println(emp1.hashCode());
		System.out.println(emp2.hashCode());
		
		String name= "Arya";
		name = name.concat("Rajdeep");
		System.out.println(name);
		
		StringBuilder sb = new StringBuilder("Arya");
		sb.append("Rajdeeep");
		System.out.println(sb.toString());
		
	}

}
