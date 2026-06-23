package com.kh.control.practice;

import java.util.Scanner;

public class Practice1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("점수를 입력하세요 : ");
		int score = sc.nextInt();
		char grade = 'E';
		
		if(score < 0 || score > 100) {
			System.out.println("성적 입력은 0~100점 사이값으로 입력해 주세요.");
		}else if(score <= 59) {
			grade = 'F';
		}else if(score <= 69) {
			grade = 'D';
		}else if(score <= 79) {
			grade = 'C';
		}else if(score <= 89) {
			grade = 'B';
		}else {
			grade = 'A';
		}
		System.out.println("당신의 성적은 " + grade + "입니다.");
	}
}
