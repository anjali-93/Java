package com.array.app;

import java.util.Scanner;

public class LargestElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = new int[5];
		int max =0;
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the Array : ");
		 max = arr[0];
		for(int i = 0; i < 5; i++ ) {
			arr[i] = scanner.nextInt();
			
			 if(max < arr[i]) {
				 max = arr[i];
				 
			 }
			}
		System.out.println("Maximum Number : " + max);
scanner.close();
	}

}
