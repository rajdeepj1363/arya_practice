package com.starpattern;

public class ReversedLeftFaced {

	public static void main(String[] args) {
		
//		*****
//		 ****
//		  ***
//		   **
//		    *
		
		for(int i=5;i>0;i--) // 5 ; 4
		{
			for(int k=5;k>i;k--) // 5; 5>5 ; 5, 5>4; 4>4
			{
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) // 1
			{
				System.out.print("*");
			}
			System.out.println();
		}
		
		
//		* * * * * 
//		 * * * * 
//		  * * * 
//		   * * 
//		    * 
		
//		for(int i=1;i<=5;i++) {
//			for(int j=1;j<=i-1;j++) {
//				System.out.print(" ");
//			}
//			for(int k=1;k<=5-i+1;k++) {
//				System.out.print("* ");
//			}
//			System.out.println("");
//		}
		
		for(int i=5;i>0;i--) // 5 ; 4
		{
			for(int k=5;k>i;k--) // 5; 5>5 ; 5, 5>4; 4>4
			{
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) // 1
			{
				System.out.print("*");
			}
			for(int l=1;l<i;l++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		
		
//		1 
//		1 2 
//		1 2 3 
//		1 2 3 4 
//		1 2 3 4 5 
		
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		
		System.out.println();
		int count = 1;
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(count++ +" ");
			}
			System.out.println();
		}
		

	}

}
