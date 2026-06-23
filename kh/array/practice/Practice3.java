package com.kh.array.practice;

import java.util.Scanner;

public class Practice3 {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      
      int N = sc.nextInt(); //숫자 N 입력
      int M = sc.nextInt(); //숫자 M 입력
      int[] Arr = new int[N]; //N칸만큼의 공간을 지닌 배열 지정
      
      for(int n = 0; n < M; n++) {//M번만큼 반복
      int i = sc.nextInt(); //숫자 i 입력
      int j = sc.nextInt();	//숫자 j 입력
      int k = sc.nextInt(); //숫자 k 입력
      
      for(int idx = (i-1); idx <= (j-1); idx++){
          Arr[idx] = k; // Arr의 i-1번 칸에 k 입력
      	}
      }
      for(int num : Arr){
      System.out.print(num + " ");
      }
   }
}