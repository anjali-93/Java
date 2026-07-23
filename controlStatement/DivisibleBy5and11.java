package com.controlStatement.app;

import java.util.Scanner;

public class DivisibleBy5and11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num ;
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the Number : ");

		num = scanner.nextInt();
		
		if(num % 5 == 0 && num % 11 == 0)
			System.out.println("The number " + num + " is divisible by 5 and 11 " );
		else 
			System.out.println("The number " + num + " is not divisible by 5 and 11 " );
		
		scanner.close();
		

	}

}
