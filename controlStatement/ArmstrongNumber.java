package com.controlStatement.app;


public class ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 153,rem ;
		int arm=0;
		int len =0;
		
		// first we find the length of the number
		
		int t1 = num;
		
		while(t1 != 0) {
			t1 = t1 /10; 
			len = len+ 1;
		}
		
//		find no armstrong or not
		int t2 = num;
		while(t2 != 0) {
			rem = t2 % 10;
			int mul = 1;
			for(int i = 1; i <= len ; i++) {
				mul = mul * rem;
			}
			 arm = arm + mul ;
			 t2 = t2 / 10;
//			 System.out.println("Calculated value : " + arm);
		}
		
		if(num == arm)
			System.out.println("Armstrong Number");
		else
			System.out.println("Not Armstrong Number");
	}

}
