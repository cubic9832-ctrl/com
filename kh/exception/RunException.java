package com.kh.exception;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.InputMismatchException;
import java.util.Scanner;

public class RunException {
	
	//1. try~catch
	
	public void examException1() {
		try(Scanner sc = new Scanner(System.in);) {
			System.out.print("a/b...a : ");
			int a = sc.nextInt(); // InputMismatchException 발생 가능
			
			System.out.print("2번째 숫자 입력 : "); 
			int b = sc.nextInt(); // InputMismatchException 발생 가능
			
			System.out.printf("%d / %d = %d \n", a, b, a/b);
			System.out.println("계산 완료");
	}catch(InputMismatchException e) {
		System.out.println("입력 오류 발생");
	}catch(ArithmeticException e) {
		System.out.println("수학적 에러 발생 : " + e.getMessage());
	}catch(Exception e) {
		e.printStackTrace();
		
		System.out.println("examException1() 정상 종료");
		}
	}
	
	//2. throws: 직접 예외를 처리하는 것이 아니라 이 메서드를 호출한 곳으로 예외처리를 위임.
	public void examException2() {
		
		//Scanner처럼 입력받기 위한 객체
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		
		
		/*
		br.read(); -> CheckedException으로 반드시 예외 처리를 해야 하는 메서드(강제) 
		try {
			br.read(); -> CheckedException으로 반드시 예외 처리를 해야 하는 메서드
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} //한줄씩 입력받는 메서드
		
		2.위임
		throws를 통해서 예외를 examException2를 호출한 곳으로 전달한다.
		public void examException2() throws IOEexception	
		*/
		try {
			String str = br.readLine();
			System.out.println(str);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

}

