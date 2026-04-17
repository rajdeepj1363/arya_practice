package com.finalizeKeyword;

public class MyCllass {
	int id;
	public MyCllass()
	{
		this.id = 10;
	}
	public static void main(String[] args) {
		
		MyCllass obj = new MyCllass();
		obj = null;
		String s = null;
		
		Runtime.getRuntime().gc(); //System.gc();
	}
	
	@Override
	public void finalize()
	{
		System.out.println("my bin is cleared");
	}
}
