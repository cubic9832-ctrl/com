package com.kh.inherit;

public class Man {
	private String name;
	
	public Man() {
		super();
		System.out.println("Man의 기본 생성자");
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public void tellYourName() {
		System.out.println("my name is " + name);
	}
}
