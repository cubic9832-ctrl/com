package com.kh.loop;

import java.util.Scanner;

public class Practice1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		/*
		 * 커피 주문 키오스크
		 * 
		 *[출력]
		 *아메리카노(1100원)를 몇 잔 구매하시겠습니까? : n
		 *
		 *1잔 -> 1100원
		 *2잔 -> 2200원
		 *3잔 -> 3300원
		 *...
		 *n잔 -> n원
		 *결제하실 금액은 xxxx원입니다.
		 * */
		
		/*
		System.out.println("아메리카노를 몇 잔 구매하시겠습니까? : ");
		int n = sc.nextInt();
		int sum = 0;
		
		for(int i = 0; i < n; i++) {
			sum += 1100;
		System.out.println(i + 1 + "잔 -> " + i * 1100 + "원입니다.");
		}
		System.out.printf("결제하실 금액은 %d원입니다.\n", sum);
		*/
		
		//1~00까지의 합을 구하라
		int sum = 0;
		for(int i=1; i < 101; i++) { //100
			sum += i;
		}
		System.out.println("1~100까지의 합 : " + sum);
	}
}


