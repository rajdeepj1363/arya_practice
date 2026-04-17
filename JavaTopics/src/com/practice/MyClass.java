package com.practice;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

import javax.smartcardio.ResponseAPDU;


public class MyClass implements EmptyInterface {
	void m1(String a)
	{
		System.out.println("Hi");
	}
	void m1(int a)
	{
		System.out.println("Hi");
	}
	void m1(Character a)
	{
		System.out.println("HiB");
	}
	static void display()
	{
		System.out.println("From Class");
	}
	
	public void myDisplay()
	{
		System.out.println("Java");
	}
	public static void main(String[] args){
		// TODO Auto-generated method stub
		MyClass obj = new MyClass();
		obj.display();
		obj.myDisplay();
		EmptyInterface.display();
		
		Integer a = 2;
		String b = "a";
		StringBuilder sb = new StringBuilder("a");
		System.out.println(a+2);
		System.out.println(a);
		System.out.println(b.concat("r"));
		System.out.println(b);
		System.out.println(sb.append("r"));
		System.out.println(sb);
		
		
		try(FileWriter fw = new FileWriter("D:/abc.txt");)
		{
			for(int i=0;i<sb.length();i++)
				fw.write(sb.charAt(i));
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		Queue<String> q = new PriorityQueue<String>();
		
	}

}
