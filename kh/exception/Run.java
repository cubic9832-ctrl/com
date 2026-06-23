package com.kh.exception;

import java.util.InputMismatchException; // 1. Import 추가
import java.util.Scanner;

public class Run {

	/*
	 * 에러의 종류
	 * -시스템 에러 : 하드웨어/OS 장애 -> 코드로 해결 X
	 * -컴파일 에러 : 문법 오류 -> 개발자가 알아채고 수정하기가 간단함.
	 * -런타임 에러(= 예외 Exception) : 실행 중 발생, 개발자가 바로 처리해서 대응 
	 * -논리 에러 : 실행은 정상적으로 되지만 결과가 의도와 다르게 나옴 -> 발견, 수정 어려움
	 * * 예외처리를 하는 이유
	 * 프로그램이 비정상적인 종료를 하면 안 된다 -> 가용성 : 복구 가능한 흐름으로 만들어서 사용자의 불편을 없애기 위해.
	 * * */
	
	public static void main(String[] args) {
		/*
		
		Scanner sc = new Scanner(System.in);
		
		int num1 = 0, num2 = 0;
		
		//try-with-resource
		//리소스를 사용하고 자동 반납
		//try(Scanner sc = new Scanner(System.in);{

		try {
			System.out.print("1번째 숫자 입력 : ");
			num1 = sc.nextInt(); // InputMismatchException 발생 가능
			
			System.out.print("2번째 숫자 입력 : "); 
			num2 = sc.nextInt(); // InputMismatchException 발생 가능
			
			System.out.println("num1 / num2 = " + (num1 / num2)); // ArithmeticException 발생 가능
			
		} catch (InputMismatchException e) {
			System.out.println("숫자만 입력해주세요.");
		} catch (ArithmeticException e) { // 2. 오타 수정 및 닫는 괄호(}) 정렬
			System.out.println("0으로 나눌 수 없습니다: " + e.getMessage());
		}finally { //try, catch 여부와 상관없이 무조건 1번 실행되는 코드
			sc.close();
		System.out.println("프로그램 정상 종료 (끝)");
		} // main 메서드 끝
		
		*/
		
		RunException re = new RunException();
		re.examException2();;
	}
}