package com.kh.object.ex1;

/*
 * 해당 클래스는 객체를 생성하기 위한 클래스가 아니라
 * 실행을 위한 main문을 포함한 클래스
 * */

public class Run {

	public static void main(String[] args) {
		//학생
		
		//객체를 생성할 때
		//class명 객체 이름; -> class 타입의 참조 변수
		Student choi;
		//객체 이름 = new class명() -> 새로운 class 타입의 메모리가 생성됨 -> 객체 생성
		choi = new Student();
		
		//choi가 가진 주소값의 메모리에 있는 name에 "최지원" 대입
		choi.name = "최지원";
		choi.age = 18;
		choi.myInfo();
		
		Student kim = new Student();
		
		kim.name = "김민수";
		kim.age = 19;
		kim.myInfo();
		
		System.out.println(choi);
		System.out.println(kim);
	}

}
