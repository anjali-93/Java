package com.array.app;

import java.util.Scanner;

public class CountEvenOrOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = new int[4];
		int even = 0, odd = 0;
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the Array : ");
		for(int i = 0; i < 4; i++) {
			arr[i] = scanner.nextInt();
		}
		
		for(int i = 0; i < 4; i++) {
			
			if(arr[i] % 2 == 0) {
				
				even++;
				
			}
			else {
				odd++;
				
			}
//			System.out.println(count);
		}
		System.out.println("even : " + even);
		System.out.println("odd : " + odd);
		
scanner.close();
	}

}
