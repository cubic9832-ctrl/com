package com.kh.array;

import java.util.Scanner;

public class Practice1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int N = sc.nextInt();//가로 N
		int M = sc.nextInt();//세로 M
		
		int[][] A = new int[N][M]; //정수 행렬 A
		int[][] B = new int[N][M]; //정수 행렬 B

		for(int i = 0; i < A.length; i++) {
			for(int j = 0; j <A[i].length; j++) {
				A[i][j] = sc.nextInt();
			}
		}
		for(int i = 0; i < B.length; i++) {
			for(int j = 0; j <B[i].length; j++) {
				B[i][j] = sc.nextInt();
			}
		}
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < M; j++) {
				System.out.print(A[i][j] + B[i][j] + " ");
			}
			System.out.println();
		}
	}
}
