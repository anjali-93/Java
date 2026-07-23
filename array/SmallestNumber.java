package com.array.app;

import java.util.Scanner;

public class SmallestNumber {
	public static void main(String[] args) {
		int[] arr = new int[4];
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the Array Element : ");
		 for(int i = 0; i < 4; i++) {
			 arr[i] = scanner.nextInt();
		 }
		 int min = arr[0];
		 for(int i = 1; i< 4; i++) {
			 if(min > arr[i]) {
				 min = arr[i];
			 }
		 }
		 System.out.println("Smallest Number in an Array : " + min);
		
		scanner.close();
		
	}

}
