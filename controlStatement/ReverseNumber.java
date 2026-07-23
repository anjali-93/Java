package com.controlStatement.app;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num, rev =0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		num = sc.nextInt();
		while(num != 0) {
			int rem = num % 10;
			rev = rem + rev * 10;
			num = num / 10;	
		}
			System.out.println(rev);
			sc.close();
	
	
	}

}
