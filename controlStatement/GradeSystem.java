package com.controlStatement.app;

import java.util.Scanner;

public class GradeSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum , percentage, sciMark , mathMark, hindiMark , engmark , sstMark ;
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter Science Marks : ");
		sciMark = scanner.nextInt();
		
		System.out.println("Enter Math Marks : ");
		mathMark = scanner.nextInt();
		
		System.out.println("Enter the Hindi Marks : ");
		hindiMark = scanner.nextInt();
		
		System.out.println("Enter the English Marks : ");
		engmark = scanner.nextInt();
		
		System.out.println("Enter the Social Studies Marks : ");
		sstMark = scanner.nextInt();
		
		sum = sciMark + mathMark + hindiMark + engmark + sstMark ;
		
		percentage = (sum *100) / 500;
		System.out.println(percentage);
		
		if(percentage >= 80)
			System.out.println("Grade A");
		else if (percentage < 80 && percentage >= 70) 
			System.out.println("Grade B");
		else if (percentage >= 60 && percentage < 70) 
			System.out.println("Grade C");
		else if (percentage >= 40 && percentage < 60) 
			System.out.println("Grade D");
		else 
			System.out.println("FAIL");
		
		scanner.close();

		
		
		
		
		}

}
