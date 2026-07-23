package com.string.app;


public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String string = "hello" ;
		String string2 = "";
		
		
		for(int i = 0; i < string.length() ; i++) {
		string2 = string.charAt(i) + string2;
		}
		System.out.println(string2);
		
		

	}

}
