package com.designPatterns.singleton;

public class MainClass {

	public static void main(String[] args) {
		
		SoloClassObject obj = SoloClassObject.getInstance();
		SoloClassObject obj1 = SoloClassObject.getInstance();
		SoloClassObject obj2 = SoloClassObject.getInstance();
		obj.display();
		
		System.out.println(obj.hashCode());
		System.out.println(obj1.hashCode());
		System.out.println(obj2.hashCode());
	}

}

