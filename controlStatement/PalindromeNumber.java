package com.controlStatement.app;

import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num , reverseNumber = 0 , Reminder; 
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number : ");
		num = scanner.nextInt();
		int temp = num;
		
		while(temp != 0) {
			Reminder = temp % 10;
			reverseNumber = reverseNumber * 10 + Reminder;
			temp = temp / 10 ;
		}
		
		if(num == reverseNumber)
			System.out.println("Palindrome Number");
		else 
			System.out.println("Not Palindrome Number");
		scanner.close();
		

	}

}
