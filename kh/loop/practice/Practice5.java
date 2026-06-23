package com.kh.loop.practice;

import java.util.Scanner;

public class Practice5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int sum = 0;
		
		while(true){
		System.out.print("숫자 입력 : ");
		int num = sc.nextInt();
			if(num < 0) {
				System.out.println("총합: " + sum);
				break;
			}
			sum += num;
		}

	}
}
