package com.array.app;

import java.util.Scanner;

public class ReplaceNegativeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = new int[4];
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the Array Element : ");
		
		for(int i = 0; i < arr.length; i++) {
			arr[i] =  scanner.nextInt();
			if(arr[i] < 0)
				arr[i] = 0;
			
		}
		
		for(int i = 0 ; i < arr.length; i++)
			System.out.print(" " + arr[i]);
		
		scanner.close();
	}
	

}
