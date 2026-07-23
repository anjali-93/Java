package com.controlStatement.app;

public class LeapYear {
  public static void main(String[] args) {
	  int year = 2000;
	  if(year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
		  System.out.print("Leap Year");
	  }
	  else
		  System.out.print(" not  a Leap Year");
		  
	  
  } 
}
