package com.array.app;

import java.util.Scanner;

public class DivisibleBy5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr =  new int[4];
		int counter = 0;
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the Array Element : ");
		
		for(int i = 0 ; i < arr.length; i++) {
			arr[i] = scanner.nextInt();
		}
		for(int i = 0 ; i < arr.length; i++) {
			if(arr[i] % 5 == 0)
				counter++;
			
		}
		System.out.println("Count the Element Divisible by 5 : " + counter);
		
		
scanner.close();
	}

}
