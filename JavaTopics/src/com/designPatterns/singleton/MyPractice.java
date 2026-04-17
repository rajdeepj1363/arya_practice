package com.designPatterns.singleton;

/*Singleton Design Pattern is a design pattern that ensures a class has only one instance and provides a global point of access to it. 
This pattern is particularly useful when exactly one object is needed to function actions across the system.*/

/*static object
private constructor
static method*/

/*Here we have declared getInstance() static so that we can call it without instantiating the class. 
The first time getInstance() is called it creates a new singleton object and after that, it just returns the same object.
*/


// Using synchronized we can create singleton class in multi-threading environment also but it can cause slow performance, so we can use Double check locking mechanism. 

public class MyPractice {
	// lazy
	
	 private static MyPractice object;
	 
	 private MyPractice() {
	        System.out.println("Singleton is Instantiated.");

	 }
	 
	 private static synchronized MyPractice getInstance() { 
		 if(object == null) 
		 { 
			 object = new MyPractice(); 
		 }
		return object;
	 }
	
		/*
		 * public static void objFunc() {
		 * System.out.println("Singleton is Instantiated."); }
		 */
//------------------------------------------------------------------
	 
	 
	// eager
	/*
	 * private static MyPractice object = new MyPractice();
	 * 
	 * private MyPractice() {
	 * 
	 * }
	 * 
	 * private static MyPractice getInstance() {
	 * 
	 * if(object == null) { synchronized(MyPractice.class) { object = new
	 * MyPractice(); } return object; }
	 * 
	 * 
	 * return object;
	 * 
	 * }
	 */

}
