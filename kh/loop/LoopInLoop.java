package com.kh.loop;

public class LoopInLoop {

	public static void main(String[] args) {
	//규칙성을 가지고 반복하는 코드는 반복문을 활용할 수 있다.
		
		for(int j = 2; j <= 9; j++) {
			for(int i = 1; i <= 9; i++) {
				System.out.printf("%d * %d = %d \n", j, i, (j * i));
			}
		}
	}
}