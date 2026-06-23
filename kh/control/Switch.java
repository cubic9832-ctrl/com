package com.kh.control;

import java.util.Scanner;

public class Switch {
	/*
	 	switch
	 	:값이 정확하게 일치(동등 비교)하는 경우 특정 코드를 실행한다.
	 
	  + break : switch문 실행 도중 break 발생 시 탈출.
	 */

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		/*
		 	정수를 입력 받아
		 	1일 경우, 5일 경우 -> 빨간색입니다.
		 	2일 경우 -> 파란색입니다.
		 	3일 경우 -> 초록색입니다.
		 	나머지 -> 잘못 입력하셨습니다.
		 	를 출력하라
		 */
		/*System.out.println("정수 입력 : ");
		int num = sc.nextInt();
		
		switch(num) {
		case 1:
		case 5:
			System.out.println("빨간색입니다.");
			break;
		case 2: 
			System.out.println("파란색입니다.");
			break;
		case 3:
			System.out.println("초록색입니다.");
			break;
		default:
			System.out.println("잘못 입력하셨습니다.");
		}
		*/
		
		/*
		 * 과일을 구매하는 프로그램
		 * 구매하려는 과일 입력 시
		 * 그에 맞는 가격이 출력되게 해보자.
		 * 
		 *  [console]
		 *  구매 가능 과일 [사과(2000), 바나나(3000), 수박(8000)]
		 *  선택 : (과일 이름 입력)
		 *  
		 *  xxx의 가격은 xxx입니다. / 잘못 입력하셨습니다.
		 */
		
		/*
		System.out.println("구매 가능 과일 [사과, 바나나, 수박]");
		System.out.print("선택 : ");
		String fruit = sc.next();
		
		switch(fruit) {
		case "사과":
			System.out.println("사과의 가격은 2000입니다.");
			break;
		case "바나나":
			System.out.println("바나나의 가격은 3000입니다.");
			break;
		case "수박":
			System.out.println("수박의 가격은 8000입니다.");
			break;
		default:
			System.out.println("잘못 입력하셨습니다.");
			} */
		
		/*
		 월을 입력 받아 해당 월의 마지막 날이 며칠인지 출력하는 프로그램
		 
		 [console]
		 월 입력: XX
		 xx월은 xx일까지 있습니다.
		 
		 1,3,5,7,8,10,12 -> 31일
		 2 -> 28일
		 4, 6, 9, 11 -> 30일
		 */
		
		System.out.print("월 입력 : ");
		int month = sc.nextInt();
		
		switch(month) {
		case 2: 
			System.out.printf("%d월은 28일까지 있습니다.", month);
			break;
		case 4,6,9,11:
			System.out.printf("%d월은 30일까지 있습니다", month);
			break;
		default:
			System.out.printf("%d월은 31일까지 있습니다", month);
			break;
		}
	}
}
