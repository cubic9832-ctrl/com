package com.kh.array.practice;

import java.util.Scanner;

public class Practice4 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int[] Arr = new int[31];//Arr 배열의 크기를 31로 배치
		
		
		for(int i = 0; i < 28; i++) {//28번만큼 입력 반복
			int n = sc.nextInt(); //숫자 n 입력
			Arr[n] = n; //n번째 배열에 n 입력
		}
		for(int i = 0; i < Arr.length; i++) {
			boolean isTrue = Arr[i] == i;//i번째 칸에 들어있는 숫자가 i가 맞는지 체크
			if(isTrue == false){
				System.out.println(i);
			}
		}
	}
}

