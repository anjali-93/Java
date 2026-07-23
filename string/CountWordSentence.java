package com.string.app;

public class CountWordSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String string = "i ma46890 ";
		int count = 0;
		
		for(int i = 0 ; i<string.length(); i++) {
			if(string.charAt(i) == '0' || string.charAt(i) == '1' || string.charAt(i) == '2' || string.charAt(i) == '3' ||
					string.charAt(i) == '4' || string.charAt(i) == '5' || string.charAt(i) == '6' ||
							string.charAt(i) == '7' || string.charAt(i) == '8' || string.charAt(i) == '9')
				count++;
			
		}
		
		
		System.out.println(count);
	}

}
