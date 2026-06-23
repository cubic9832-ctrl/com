package com.kh.loop;

import java.util.Scanner;

public class While {

	public static void main(String[] args) {
		/*
		 * while문
		 * 
		 * while(조건식){
		 * 	반복할 코드
		 *  +[탈출이 가능한 구조]
		 * }
		 * 
		
		for(int i = 0; i < 10; i++) {
			System.out.println("안녕하세요.");
		}
		
		int i = 0; //조건식에 사용할 값이 있어야 함.
		while(i<10) {
			System.out.println("안녕하세요.");
			i++; //조건에 영향을 주는 증감
		}
		
		//사용자가 0을 입력할 때까지 반복해서 입력받아 그대로 출력
		/// 
		/// 
		 Scanner sc = new Scanner(System.in);
		int n = 1;		
		while(n != 0) {
			n = sc.nextInt();
			System.out.println(n);
			
			*/
		
		//랜덤값(1~100) 하나 생성
		//1~랜덤값까지의 합을 while
		//[console]
		//랜덤값 : n
		// 1~100까지의 합: xx
		
		Scanner sc = new Scanner(System.in);
		
		int n = (int)(Math.random() * 100) + 1;
		System.out.println("랜덤값 : " + n);
		
		int sum = 0, j = 1;
		while(j <= n) {
			sum += j;	
			j++;
		}
	}

}
