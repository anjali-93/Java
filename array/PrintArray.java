package com.array.app;

import java.util.Scanner;

public class PrintArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = new int[10] ;
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the Array Element : ");
		for(int i = 0 ; i < 4 ; i++) {
			System.out.println("Enter the Position of : " + i);
			arr[i] = scanner.nextInt();
		 
		}
		System.out.print("[");
		for(int i = 0 ; i < 4 ; i++)
			System.out.print( arr[i]);
		System.out.print("]");
		
		scanner.close();

	}

}
