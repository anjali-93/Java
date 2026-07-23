package com.controlStatement.app;

import java.util.Scanner;

public class CheckPositive_Negative_Zero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num;
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the number: ");
		num =sc.nextInt();
		if(num > 0 )
			System.out.println("Positive");
		else if (num < 0) 
			System.out.println("Negative");
		else {
			System.out.println("Zero");
		}
			
sc.close();
	}
	
}
