package com.kh.control.practice;

import java.util.Scanner;

public class Practice2 {
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("# 입력 : ");
		int dice1 = sc.nextInt();
		int dice2 = sc.nextInt();
		int dice3 = sc.nextInt();
		
		int result = 0;
		
		if (dice1 == dice2 && dice2 == dice3) {
			result = 10000 + dice1 * 1000;
		}else if(dice1 == dice2 || dice2 == dice3) {
			result = 1000 + dice2 * 100;
		}else if(dice1 == dice3) {
			result = 1000 + dice1 * 100;
		}else {
			int maxDice = dice1 > dice2 ? dice1 : dice2;
			maxDice = maxDice > dice3 ? maxDice : dice3;
			result = maxDice * 100;
		}
		System.out.printf("# 출력 : \n%d", result);		
	}	
}
