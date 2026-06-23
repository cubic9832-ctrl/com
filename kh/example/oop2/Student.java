package com.kh.example.oop2;

public class Student {
	
	//필드
	private int grade;
	int classroom;
	String name;
	double height;
	char gender;
	
	//생성자
	
	//메서드
	//(alt + shift + s) + r
	
	/*
	{
		//초기화 블록
		grade = 1;
		classroom = 3;
		name = "하형철";
		height = 170;
		gender = '남';
	}
	*/
	
	public int getGrade() {
		return grade;
	}
	
	public void setGrade(int grade) {
		this.grade = grade;
	}
	
	public int getClassroom() {
		return classroom;
	}
	
	public void setCalssroom(int classroom) {
		this.classroom = classroom;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public double getHeight() {
		return height;
	}
	
	public void setHeight(double height) {
		this.height = height;
	}
	
	public char getGender() {
		return gender;
	}
	
	public void setGender(char gender){
		this.gender = gender;
	}
	
	public String information() {
		return grade + "학년\n" + classroom + "반\n" + "이름 :" + name +"\n" + "키 " + height + "cm\n" + "성별 : " + gender;
				
	
	}
}