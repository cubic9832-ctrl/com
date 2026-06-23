package com.kh.basic;

public class Conversion {
	/*
	  형변환
	  자료형을 다른 자료형으로 변경하는 것
	  
	  자동 형변환
	  연산 시에 두 개의 항을 하나의 자료형으로 일치시켜야 연산이 가능하다
	  -> 데이터 손실이 적은 방향으로 컴파일러가 직접 형변환을 해 준다.
	  
	  명시적 형변환
	  자동 형변환이 되지 않는 조건에서 개발자가 직접 진행하는 것(데이터 손실 가능)
	 * */

	public static void main(String[] args) {
		double pi = 3.1415;
		int num = (int)pi;
		//출력 결과 3
		System.out.println(num);
		
		
		//long -> int 변환 시 메모리 기준으로 자르기 때문에 연관성이 없는 숫자가 나온다.
		long longNum = 3000000000000000000L;
		int intNum = (int)longNum;
		System.out.println(intNum);
		
		char ch = 'a';
		System.out.println("a : " + ch);
		System.out.println("a : " + (int)ch);
		System.out.println("b : " + (ch +1));
		System.out.println("b : " + (char)(ch + 1));
		System.out.println("b : " + (char)(98));
	}

}
