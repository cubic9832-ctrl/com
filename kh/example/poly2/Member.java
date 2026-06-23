package com.kh.example.poly2;

public class Member {
	
	private String name;
	private int age;
	private char gender;
	private int couponCount;
	
	Member(){
		
	}
	
	Member(String name, int age, char gender){
		this.name = name;
		this.age = age;
		this.gender = gender;
	}

	@Override
	public String toString() {
		return "Member [name=" + name + ", age=" + age + ", gender=" + gender + ", couponCount=" + couponCount + "]";
	}
	
}