package com.string.app;

public class PalindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String string = "Level";
		
		String string2 =  string.toLowerCase();
		String str = "";
	
		for(int i = 0; i < string.length(); i++) {
			str = string2.charAt(i) + str;
		}
//	System.out.println(str);
		if(str.equals(string2))
			System.out.println("Palindrome String ");
		else
			System.out.println("Not Palindrome String");
	
	}

}
