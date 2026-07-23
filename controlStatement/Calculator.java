package com.controlStatement.app;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String yn;
		do {
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the First Number :");
		int num1 = sc.nextInt();
		
		System.out.println("Enter the Second Numbemr : ");
		int num2 = sc.nextInt();
		
		System.out.println("Enter the OPerator  : + - / % * ");
		String  Operator =  sc.next();
		
		int result;
		
		switch(Operator)
		{
		
		case"+" :
			result = num1 + num2 ;
			System.out.println("Addtion : " + result);
			break;
			
		case"-" :
			result = num1 - num2 ;
			System.out.println("Subtraction : " + result);
			break;
			
		case"/" :
			result = num1 / num2 ;
			System.out.println("Division : " + result);
			break;
			
		case"%" :
			result = num1 % num2 ;
			System.out.println("Modulous : " + result);
			break;
			
		case"*" :
			result = num1 * num2 ;
			System.out.println("Multiplication : " + result);
			break;
			
		default :
				System.out.println("Please make sure you choose mentioned operator : ");
				break;
			
		
		}
		
		
		System.out.println("Do you want to continue the calculations : ");
		yn  = sc.next();
		sc.close();

		}
		while(yn.equals("Y") || yn.equals("y"));
		
		
		
	}
	
}
