package com.controlStatement.app;

import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num;
		System.out.println("Enter the Number : ");
		Scanner sc = new Scanner (System.in);
		num = sc.nextInt();
//		System.out.println("Number : ");
		if(num % 2 == 0) {
			System.out.println("Number is even");
		}
		else {
			System.out.println("Number is Odd");
		}
		sc.close();
		

	}

}
