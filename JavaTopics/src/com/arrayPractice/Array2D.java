package com.arrayPractice;

import java.util.Arrays;
import java.util.Scanner;

public class Array2D {

	public static void main(String[] args) {
		
		/* Index representation of 2D array below Aij 
		 *       [ 00  01  02 ] 
		 *       [ 10  11  12 ]
		 *       [ 20  21  22 ]
		 *       
		 *       
		 *       1 1 1 0 0 0 				i = 0 ;  i < 4 ; i++ ------ j = 0; j < 4 ; j++
		 *       0 1 0 0 0 0 				sum = arr[i][j] + arr[i][j+1] + arr[i][j+2] + arr[i+1][j+1] + arr[i+2][j] + arr[i+2][j+1] + arr[i+2][j+2]
		 *       1 1 1 0 0 0
		 *       0 2 2 2 0 1
		 *       0 1 2 0 0 0
		 *       2 0 0 0 0 0
		 *       

		 * 
		 */
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of 2D array - Rows ?");
		int rows = sc.nextInt();
		System.out.println("Now enter - Columns ?");
		int col = sc.nextInt();
		int[][] intArr2D = new int[rows][col];
		
		for(int i=0;i<intArr2D.length;i++) // If you take 2DArray.length ---> Gives number of elements in a row
		{
			for(int j=0;j < intArr2D[i].length;j++) // Calculates vertical column length
			{
				System.out.println("Taking input for intArr2D["+i+"]["+j+"] index");
				int input = sc.nextInt();
				intArr2D[i][j] = input; // [0][0], [0][1], [0][2]
			}
		}
		
		for(int i=0;i<intArr2D.length;i++) // If you take 2DArray.length ---> Gives number of elements in a row
		{
			for(int j=0;j < intArr2D[i].length;j++) // Calculates vertical column length
			{
				System.out.print(intArr2D[i][j]+" ");
			}
			System.out.println();
		}
		
		System.out.println(Arrays.deepToString(intArr2D)); // watch its output to understand why we have intArr2D.length & intArr2D[i].length in for loop
		
		

	}

}
