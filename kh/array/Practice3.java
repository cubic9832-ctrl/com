package com.kh.array;

import java.util.Scanner;

public class Practice3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		boolean[][] square = new boolean[100][100];
		int sum = 0;
		
		for(int i = 0; i < n; i++) {
			int point1 = sc.nextInt();
			int point2 = sc.nextInt();
			for(int j = point1; j < (point1 + 10); j++) {
				for(int k = point2; k < (point2 + 10); k++) {
					square[j][k] = true;
							}
				}
			}
		for(int x = 0; x < 100; x++) {
		for(int y = 0; y < 100; y++) {
		if(square[x][y] == true) {
		sum++;
					}
				}
		}
		System.out.print(sum);
	}
}
