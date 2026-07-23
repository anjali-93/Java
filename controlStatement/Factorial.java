package com.controlStatement.app;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int fact = 1, num;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : \t");
		num =sc.nextInt();
//		for (int i = 1; i <= num ; i++ ) {
//			fact = fact * i;
//			
//		}
		
		while (num !=0) {
			fact = fact * num;
			num--;
			
		}
		System.out.println("Factorial  : " + fact);
		sc.close();
	}

}
