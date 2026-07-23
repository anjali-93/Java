package com.string.app;


public class CountVowel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String string = "ABSCJIYETD";
		int count = 0 , conso = 0;
		
		String string2 = string.toLowerCase();
		
		for(int i = 0; i < string.length(); i++) {
	
		if(string2.charAt(i) == 'a' || string2.charAt(i) == 'e' || string2.charAt(i) == 'o' || 
			string2.charAt(i) == 'i' || string2.charAt(i) == 'u' ) {
			count++;
		}
		
		else {
		
			conso++;
			}
		}
		
		System.out.println("Vowel : " + count);
		System.out.println("Consonent : " + conso);
	}

}
