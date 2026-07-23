package com.controlStatement.app;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub 
//		String name = "Anjali";
		String name;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the Name or String For reverse : ");
		name = scanner.next();
		String rev = " ";
		int leng = name.length();
		for (int i= leng - 1 ;i >= 0; i--) {
			rev = rev + name.charAt(i);
		}
		System.out.println(rev);
		scanner.close();
	}

}
