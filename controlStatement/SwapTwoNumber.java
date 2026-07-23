package com.controlStatement.app;

import java.util.Scanner;

public class SwapTwoNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1 , num2 , num3 ;
		System.out.println("Enter Two Number : ");
		Scanner sc = new Scanner (System.in);
		num1 = sc.nextInt();
		num2 = sc.nextInt();
		System.out.println("Before Swapping :");
		System.out.println("num1 : " + num1 + " num2 : " + num2);
		System.out.println("After  Swapping :");
		num3 = num1 ;
		num1 = num2 ;
		num2 = num3 ;
		System.out.println("num1 : " + num1 + " num2 : " + num2);
		sc.close();
	}

}
