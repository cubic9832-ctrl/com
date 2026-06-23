package com.kh.example.oop2;

public class Run {

	public static void main(String[] args) {
		Student student = new Student();
		
		System.out.print(student.information());
		
		//setter와 getter는 값을 저장하거나 반환하는 메서드
		student.setName("김지우");
		System.out.println(student.getName());
		System.out.println(student.information());
	}

}
