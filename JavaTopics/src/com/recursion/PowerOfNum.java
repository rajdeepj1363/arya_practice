package com.recursion;

public class PowerOfNum {
	
	public static double power(double base, int exp)
	{
		System.out.println("Base: "+base+" exp: "+exp);
		if(exp < 0) exp = -1 * exp;		
		if(exp == 0)
		{
			return 1;
		}
		if(exp % 2 == 0)
		{
			double exp2 = power(base,exp/2);
			return exp2*exp2;
		}
		return base * power(base, exp-1);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(power(2,300));
		System.out.println(Math.pow(2, 3000));
	}

}
