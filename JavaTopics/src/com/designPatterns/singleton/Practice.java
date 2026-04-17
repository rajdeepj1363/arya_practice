package com.designPatterns.singleton;

public class Practice {

	private static Practice obj;
	
	private Practice()
	{
		
	}
	
	public static Practice getInstance()
	{
		if(obj == null)
		{
			synchronized(Practice.class)
			{
				if(obj == null)
				{
					obj = new Practice();
				}
				return obj;
			}
		}
		return obj;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
