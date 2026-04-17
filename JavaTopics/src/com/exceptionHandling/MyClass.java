package com.exceptionHandling;


class myException extends Exception
{
	public myException(String msg) {
		super(msg);
	}
}
public class MyClass {

	public static void main(String[] args) throws myException {
	
		throw new myException("This is an exception");

	}

}
