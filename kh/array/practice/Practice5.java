package com.kh.array.practice;

import java.util.Scanner;

public class Practice5 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt(); //바구니 수
		int[] Arr = new int[N];
		int M = sc.nextInt(); //반복 작업 수

		
		for(int i = 0; i < Arr.length; i++) {
			Arr[i] = i + 1;
		}

		for(int k=0; k < M; k++) {
			int i = sc.nextInt() -1; //i번째 바구니부터 ->index 값
			int j = sc.nextInt() -1; //j번째 바구니까지
			//i번째 인덱스 값부터 j번째 인덱스 값까지 역순으로 정렬
			//뒤의 값부터 순차적으로 앞의 값에 넣자
			//앞의 값이 사라지기 전에 보관을 잠시 해야겠다.
			while(i < j) {
				int tmp = Arr[i];
				Arr[i] = Arr[j];
				Arr[j] = tmp;
				i++;
				j--;
			}
		}
		for(int i = 0; i < Arr.length; i++) {
			System.out.print(Arr[i] + " ");
		}
	}
}
