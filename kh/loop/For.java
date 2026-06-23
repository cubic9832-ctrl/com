package com.kh.loop;

import java.util.Scanner;

public class For {
	/*
	 반복문
	 특정 코드를 여러 번 반복해서 실행하고자 할 때 사용하는 문법이다.
	 
	  for, while, do-while
	  
	 */
	public static void main(String[] args) {

			//1~5까지의 숫자를 순차적으로 출력(1 2 3 4 5)
		for(int i =1; i < 6; i++) {
			System.out.print(i + " ");
			}
		
		/*
		 * 블록 scope -> {}
		 * 자바의 지역 변수
		 * - 특정 메서드나 블록({}) 내부에서 선언하고 관리하는 변수
		 * - 해당 블록이 종료되면 블록 내부의 변수도 사라짐.*/
		
		//정수 n을 입력받아 1부터 n까지 1씩 증가시키면서 출력해라
		//[console]
		//정수 입력: n
		// 1 2 3 4 5 ... n
		Scanner sc = new Scanner(System.in);
		System.out.println("정수 입력 : "); 
		int n = sc.nextInt();
		
		for(int i =0; i < n; i++) {
			System.out.print(i + 1 + " ");
		}
	}
}
