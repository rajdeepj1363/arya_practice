package com.arrayPractice;

import java.util.Scanner;

public class SubArrayQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter size of array: ");
        int N = sc.nextInt();
        System.out.println();
        int[] arr = new int[N];
        for(int i=0;i<N;i++)
        {
            arr[i] = sc.nextInt();
        }
        
        int res = 0;
        int sum = 0;
        for(int i=0;i<N;i++)
        {
            for(int j=0;j<N-i;j++)
            {
            	System.out.println("-------- NEW WINDOW/ SUBARRAY ----------");
                sum = 0; // -1
                for(int k=j;k<=j+i;k++) 
                {
                	System.out.println();
                	System.out.println("Value of i -> "+i+" j -> "+j+" k -> "+k);
                	System.out.print(arr[k]+" ");
                	sum += arr[k]; // sum = sum + newElem
                }
                System.out.println();
                if(sum < 0)
                    res++;
            }
        }
        System.out.println(res);
	}

}
