package com.array.app;

public class AverageElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {12, 25, 34, 50 , 90};
		int sum = 0;
		for(int i = 0 ; i < arr.length; i++) {
			sum = sum + arr[i];
		}
		float average = (float) (sum / arr.length);
		System.out.println("Average Element : " + average);
	}

}
