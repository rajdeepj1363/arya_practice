package com.practice;

public class SwapParityNumLargest {
	
	public String evenSwap(String num)
	{
		
		StringBuilder sb = new StringBuilder(num);
		for(int i=0;i<sb.length()-1;i++)
		{
			for(int j=i+1;j<sb.length();j++)
			{
				int a = Integer.parseInt(Character.toString(sb.charAt(i)));
				int b = Integer.parseInt(Character.toString(sb.charAt(j)));
				System.out.println("EVEN ---- A: "+a+" B: "+b);
				if( a < b && a%2 == 0 && b%2 == 0)
				{
					 char temp = sb.charAt(i);
					 sb.insert(i,sb.charAt(j));
					 sb.insert(j, temp);
				}
			}
		}
		return sb.toString();
	}
	
	public String oddSwap(String num)
	{
		StringBuilder sb = new StringBuilder(num);
		for(int i=0;i<sb.length()-1;i++)
		{
			for(int j=i+1;j<sb.length();j++)
			{
				int a = Integer.parseInt(Character.toString(sb.charAt(i)));
				int b = Integer.parseInt(Character.toString(sb.charAt(j)));
				System.out.println("ODD ---- A: "+a+" B: "+b);
				if( a < b && a%2 != 0 && b%2 != 0)
				{
					 char temp = sb.charAt(i);
					 sb.insert(i,sb.charAt(j));
					 sb.insert(j, temp);
				}
			}
		}
		return sb.toString();
	}
	
	public static void main(String args[])
	{
		String num = "65875";
		SwapParityNumLargest obj = new SwapParityNumLargest();
		System.out.println(obj.oddSwap(obj.evenSwap(num)));
		
	}

}
