package com.kh.inherit;

public class BusinessMan extends Man{
	private String company;
	private String position;
	
	public BusinessMan(String name, String company, String position) {
		//super(); 부모 클래스의 메모리 공간을 가리키는 키워드
		//생성자의 맨 첫 번째 줄에 부모 생성자를 먼저 호출해 줘야 한다.
		super();
		//생략 시 부모의 (기본) 생성자를 호출 -> 부모의 기본 생성자가 없다면 무조건 명시적으로 써야 함.
		
		this.company = company;
		this.position = position;
		System.out.println("BusinessMan의 기본 생성자");
	}
	
	public String getCompany() {
		return company;
	}



	public void setCompany(String company) {
		this.company = company;
	}



	public String getPosition() {
		return position;
	}



	public void setPosition(String position) {
		this.position = position;
	}



	public void tellYourInfo() {
		System.out.println("my company is" + company);
		System.out.println("my position is" + position);
		super.tellYourName(); //super 키워드를 통해 부모 메모리 접근 가능
	}
}
