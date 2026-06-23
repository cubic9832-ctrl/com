package com.kh.loop.practice;

import java.util.Scanner;

public class Practice1 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("입력 : ");
		int j = sc.nextInt();
		
		for(int i = 1; i <= 9; i++) {
			System.out.printf("%d * %d = " + i * j + "\n", j, i);
		}
		
	}

}
