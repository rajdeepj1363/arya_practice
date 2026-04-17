package com;

public class SingletonClass {
	
	private static SingletonClass obj;
	
	private SingletonClass() {
		
	}

	public static  SingletonClass getInstanace() {
		if(obj == null) {
			synchronized (SingletonClass.class) {
				if(obj == null)
				{
					obj = new SingletonClass();
				}
				return obj;
				
			}
		}
		return obj;
	}
	
	
	public static void main(String[] args) {
		SingletonClass s = SingletonClass.getInstanace();
		SingletonClass s1 = SingletonClass.getInstanace();
		
		System.out.println(s.hashCode());
		System.out.println(s1.hashCode());
		
	}
	
}

