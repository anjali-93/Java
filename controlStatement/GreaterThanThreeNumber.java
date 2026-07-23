package com.controlStatement.app;

import java.util.Scanner;

public class GreaterThanThreeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a ,b, c;
		System.out.println("Enter three Number :");
		Scanner sc = new Scanner(System.in);
		 a = sc.nextInt();
		 b = sc.nextInt();
		 c = sc.nextInt();
		 System.out.println("a = " + a + " b =" + b + " c =" + c);
		 
		 if(a>b) {
			 if(a>c) {
				 System.out.println("a :" + a +" is greater than b : "+ b +" and c :  " + c);
			 }
			 else {
				 
				 System.out.println("c : " + c +" is greater than b : "+ b +" and a : " + a);
				 
			 }
		 }
		 else if(b>c) {
			 System.out.println("b : " + b +" is greater than a : "+ a +" and c : " + c);
		 }
		 else {
			 
			 System.out.println("c : " + c +" is greater than b : "+ b +" and a : " + a);
			 
		 }
		 
		 sc.close();

	}

}
