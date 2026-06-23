package com.kh.operator;

public class Operator5 {
		/*
		 증감 연산자
		 ++ : 변수에 담긴 값 1 증가
		 -- : 변수에 담긴 값 1 감소
		 
		 (증감 연산자)변수 : 전위 연산 -> "선 증감" 후 처리
		 변수(증감 연산자) : 후위 연산 -> "선 처리 "후 증감"
		 
		 * */
	public static void main(String[] args) {
		int num = 0;
		
		System.out.println(num++); //0출력 num의 값: 1
		System.out.println(++num); //2출력 num의 값: 2
		System.out.println(num--); //2출력 num의 값: 1
		System.out.println(--num); //0출력 num의 값: 0
	}

}
