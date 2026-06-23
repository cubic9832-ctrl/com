package com.kh.loop.practice;

public class Practice4 {

	public static void main(String[] args) {
		
		for(int i = 1; i <= 100; i++) {
			if(i % 7 == 0 && i % 2 != 0) {
				System.out.print(i +" ");
			}
		}
	}
}
