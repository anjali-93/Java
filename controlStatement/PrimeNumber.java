package com.controlStatement.app;

import java.util.Scanner;


public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num , temp = 0;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		num = scanner.nextInt();
		
		for (int i = 2; i < num ; i++) {
			if(num % i == 0) {
				 temp = temp + 1;
			}
		}
		if(temp >0)
			System.out.println("Not a Prime Number");
		else 
			System.out.println("Prime Number");
		scanner.close();
		

	}

}
