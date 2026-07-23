package com.array.app;

public class CopyOneArrayToAnother {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {23,21,45,67,89};
		int[] brr = new int[5];
		for(int i = 0; i < arr.length; i++) {
			brr[i] = arr[i];
			System.out.print(" " + brr[i]);
		}
		
	}

}
