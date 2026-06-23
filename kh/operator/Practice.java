package com.kh.operator;

import java.util.Scanner;

public class Practice {
	
	public static void main(String[] args) {
		/*
		 키보드로 가로, 세로 값을 실수형으로 입력 받아 사각형의 면적과 둘레는 계산하여 출력
		 면적 -> 가로 * 세로, 둘레 -> (가로 + 세로) *2
		 [console]
		 *가로 : (키보드로 입력)
		 *세로 : (키보드로 입력)
		 *
		 *면적 : ~
		 *둘레 : ~
		 *+ 소수점 2번째 자리까지만 출력
		 * */
		Scanner sc = new Scanner(System.in);
		
		System.out.print("가로 : ");
		float width = sc.nextFloat();
		
		System.out.print("세로 : ");
		float height = sc.nextFloat();
		
		System.out.printf("면적 : %.2f\n", width * height);
		System.out.printf("둘레 : %.2f\n", ((width + height) *2));
		
		
	}	
}
