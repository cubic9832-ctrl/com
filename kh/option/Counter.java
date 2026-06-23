package com.kh.option;

public class Counter {
	
	//클래스 변수 -> 프로그램 시작과 동시에 static 메모리에 별도로 할당, 프로그램 종료 시 반환
	static int count = 0;
	
	//인스턴스 변수 -> heap 메모리에 저장되는 변수
	private String name;

	public Counter(String name) {
		super();
		this.name = name;
		count++; //객체 생성 시마다 1증가
	}
	
	public void printCount() {
		System.out.println(name + " : " + count);
	}
	
	public static void showCount() {
		System.out.println("count : " + count);
	}
}
