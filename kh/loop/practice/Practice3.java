package com.kh.loop.practice;

import java.util.Scanner;

public class Practice3 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int t = sc.nextInt();

		int sum = 0;
		
		for(int i = 1; i <= t; i++) {
			int num1 = sc.nextInt();
			int num2 = sc.nextInt();
			sum = num1 + num2;
			System.out.printf("Case #%d: %d\n", i, sum);
		}
	}
}
