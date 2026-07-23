package com.array.app;

public class CountPositiveOrNegative {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {10, -20, -70, 80, -1};
		int positive = 0 , negative = 0;
		
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] > 0)
				positive++;
			else
				negative++;
		}
		System.out.println("Positive Element in Array : " + positive);
		System.out.println("Negative Element in Array : " + negative);

	}

}
