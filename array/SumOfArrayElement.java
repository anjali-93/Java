package com.array.app;

import java.util.Scanner;

public class SumOfArrayElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = new int[10];
		int sum = 0;
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the Array Element : ");
		
		for(int i = 0; i < 4; i++) {
			
			arr[i] = scanner.nextInt();
			sum = sum + arr[i];
		}
		
		System.out.println("Sum of the Element of an Array :"  + sum);
scanner.close();
	}

}
