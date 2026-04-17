package com.designPatterns.singleton;

public class SoloClassObject {
	
	private static SoloClassObject obj;
	
	private SoloClassObject() // private constructor so that object creation is not possible
	{
		
	}
	
	public static SoloClassObject getInstance()
	{
		if(obj == null)
		{
			synchronized(SoloClassObject.class) // Lazy Singleton
			{
				if(obj == null)
				{
					obj = new SoloClassObject();
				}
				return obj;
			}
		}
		return obj;
	}
	
	public void display()
	{
		System.out.println("Hello");
	}
}
