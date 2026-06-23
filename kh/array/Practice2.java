package com.kh.array;

import java.util.Scanner;

public class Practice2 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int N = sc.nextInt();
		int M = sc.nextInt();
		
		int[][] board = new int[N][M];
		
		for(int i = 0; i < board.length; i++) {
			for(int j = 0; j < board[i].length; j++) {
				board[i][j] = sc.nextInt();
				}
			}
		int max = board[0][0];
		int maxRow = 0;
		int maxCol = 0;
		
		for(int i = 0; i < board.length; i++) {
			for(int j = 0; j <board[i].length; j++) {
				if(board[i][j] > max) {
					max = board[i][j];
					maxRow = i;
					maxCol = j;
				}
			}
		}
		System.out.print(max + "\n" + (maxRow +1) + " " + (maxCol +1));
	}
}