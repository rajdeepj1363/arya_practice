package com.simplequestions;

import java.util.Scanner;

public class FindEligibleVoter {
	
	public void findEligibleVoter(int[] ages) {
		
		// Find if the user is eligible to vote
		
				// Take integer input from user which is his/her age
				
				//Print 'Can Vote' if user's age is equal or greater than 18 else print 'Cannot Vote'
				
				// Make sure users age is not 0 or lesser & also should not be 100 or greater, in such case print 'Invalid input'
				
				// You have array of integers containing age of different people, print for each age is Can Vote, Cannot Vote or Invalid input 
				//instead of taking input from user
				
				
//				Scanner sc = new Scanner(System.in);
//				System.out.println("Enter your age: ");
//				int age = sc.nextInt();
//				System.out.println();
				// transfer the logic to a function rather than having in main method
				
				for(int i=0; i<ages.length; i++) 
				{
					
					if(ages[i] >= 18 && ages[i] < 100 )
					{
						System.out.println(ages[i] + ": Can Vote");
					} else if(ages[i] <=0 || ages[i] >= 100) 
					{
						System.out.println(ages[i] + ": Invalid input");
					} else if(ages[i] < 18) 
					{
						System.out.println(ages[i] + ": Cannot Vote");
					}
					
				}
		
	}

	public static void main(String[] args) {
		int[] age = new int[] {10,-100,1,19,50,101,1000,-50,0,44,32,1001,60,75,86,15,4};
		FindEligibleVoter eligibleVoter = new FindEligibleVoter();
		eligibleVoter.findEligibleVoter(age);

	}

}

