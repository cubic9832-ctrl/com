package com.kh.interface1;

public class Cat implements Animal{
	//Animal 인터페이스를 구현한다고 선언하는 순간
	//인터페이스에 있는 모든 추상 메서드는 오바리이딩 해야 한다
	
	@Override
	public void speak() {
		System.out.println("야옹");
	}
	
	@Override
	public void move() {
		System.out.println("고양이가 살금살금 기어갑니다.");
	}
	
	public void eat() {
		System.out.println("냠냠");
	}
}
