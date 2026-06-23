package com.kh.array.practice;

import java.util.Scanner;

public class Practice2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt(); //숫자 n 받기
		
		int[] arr = new int[n]; // n크기만큼의 배열 만들기
		
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt(); //i부터 n까지 배열 내용 채우기
		}
		int max = arr[0];
		int min = arr[0];
		
		for(int i = 1; i < n; i++) {
			if(arr[i] < min) {
				min = arr[i];
			}
			if(arr[i] > max) {
				max = arr[i];
			}
		}
		System.out.println(min + " " + max);
	}
}
