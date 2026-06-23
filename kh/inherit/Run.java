package com.kh.inherit;

public class Run {
	
	/*
	 * 상속이란
	 * 부모 클래스의 필드와 메서드를 자식 클래스가 물려받아 사용하는 것
	 * -> 자식 객체 생성 시 -> 부모 클래스 생성자 실행 -> 자식 클래스 생성자 실행
	 * -> 부모 부분과 자식 부분이 순차적으로 메모리 구조를 만듦.
	 * 
	 * 장점
	 * 재사용성 / 생산성 증가, 유지 보수성 증가
	 * 
	 * 특징
	 * 단일 상속 : 다중 상속은 불가(부모는 하나)
	 * 
	 * super와 생성자:
	 * - 자식 생성자 첫 줄에는 super(...) 키워드를 통해서 부모 생성자 호출 필수
	 * - 생략 시 부모 클래스의 기본 생성자가 자동으로 호출됨
	 * 
	 * Object 클래스:
	 * - 모든 클래스는 Object라는 최상위 클래스를 상속 받는다.
	 * - toString(), equals(), hashcodee() 등은 모든 클래스에서 사용 가능하다.
	 * */

	public static void main(String[] args) {
		Man m1 = new Man();
		m1.setName("하형철");
		
		m1.tellYourName();
		BusinessMan m2 = new BusinessMan("김수민", "KH", "매니저");
		m2.tellYourName();
	}

}
