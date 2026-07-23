package com.controlStatement.app;

import java.util.Scanner;

public class EligibleToVote {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Your Age :");
		age = scanner.nextInt();
		
		if (age > 18) {
			System.out.println("You are Eligible to vote");
		}
		else {
			System.out.println("You are not Eligible to vote");
		}
		scanner.close();
	}

}
