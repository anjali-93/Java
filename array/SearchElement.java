package com.array.app;

public class SearchElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {12, 23, 31, 99, 10};
		 int element = 3;
		 int found = 0 ;
		 
		for(int  i = 0; i < arr.length; i++) {
			if(element == arr[i]) {
				found++;
			}
			
		}
		if(found == 1 )
			System.out.println("Element Found  ");
		else
			System.out.println("Element not Found");
	}

}
