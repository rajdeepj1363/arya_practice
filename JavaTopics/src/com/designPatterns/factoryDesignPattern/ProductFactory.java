package com.designPatterns.factoryDesignPattern;

public class ProductFactory {

	public static Product getInstance(String name)
	{
		if(name.equalsIgnoreCase("soap"))
		{
			return new Soap();
		}
		else if(name.equalsIgnoreCase("shampoo"))
		{
			return new Shampoo();
		}
		else
			return null;
	}
}
