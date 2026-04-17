package com.designPatterns.factoryDesignPattern;

public class MainClass {

	public static void main(String[] args) {
		
		Soap sp = (Soap) ProductFactory.getInstance("SOAP");
		System.out.println(sp.getPrice());
		
		Shampoo spo = (Shampoo) ProductFactory.getInstance("SHAMPOO");
		System.out.println(spo.getPrice());

	}

}
