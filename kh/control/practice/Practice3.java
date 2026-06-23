package com.kh.control.practice;

import java.util.Scanner;

public class Practice3 {
	
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("나이를 입력하세요 : ");
		int age = sc.nextInt();
		
		System.out.print("요일을 입력하세요 : ");
		String day = sc.next();
		
		String status = "";
		String sale = "(주말 할인 적용)";
		int cost = 0;
		
		if(age <= 12) {
			status = "어린이 요금입니다.";
			cost = 5000;
		}else if(age <= 18){
			status = "청소년 요금입니다.";
			cost = 7000;
		}else {
			status = "성인 요금입니다.";
			cost = 10000;
		}
		
		switch(day) {
		case "토", "일":
			System.out.printf(status + sale + "\n최종 요금은 %d입니다.", (int)(cost * 0.8));
		break;
		default:
			System.out.printf(status +"\n최종 요금은 %d입니다.", cost);
		}
	}
}
