package com.starpattern;

import java.util.Scanner;

public class RightFacedTriangleBkp {

	public static void main(String[] args) {
		
		// Right faced triangle
		
//		*
//		* *
//		* * *
//		* * * *
//		* * * * *
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter number of rows: ");
//		int input = sc.nextInt();
//		System.out.println();
		for(int i = 1; i <= 10; i++)
		{
			for(int j=0;j<i;j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
		

	}

}
