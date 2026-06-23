package com.kh.control;

import java.util.Scanner;

public class Practice1 {

	public static void main(String[] args) {
		/*
		 * 나이를 입력 받아서
		 * 13세 이하 : 어린이
		 * 14세~19세 이하 : 청소년
		 * 20세 이상 : 성인
		 * 
		 * [console]
		 * 나이 입력 : ~~
		 * ~~세는 ~~~에 속합니다.
		 */
		Scanner sc = new Scanner(System.in);
		
		System.out.println("나이 입력 : ");
		int age = sc.nextInt();
		String grade;
		
		if (age <= 13) {
			grade = "어린이";
		} else if(age <= 219) {
			grade = "청소년";
		} else {
			grade = "성인";
		}
		
		System.out.printf("%d세는 %s에 속합니다", age, grade);

	}
}
