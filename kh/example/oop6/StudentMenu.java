package com.kh.example.oop6;

public class StudentMenu {
	
	public StudentController ssm = new StudentController();
	
	public void StudentMenu() {
		Student[] students = ssm.printStudent();
		System.out.println("==학생 정보 출력==");
		for(int i = 0; i < ssm.printStudent().length; i++) {
			System.out.println(students[i].inform());	
		}
		
		System.out.println();
		System.out.println("==학생 성적 출력==");
		System.out.println("학생 점수 합계 : " + ssm.sumScore());
		System.out.println("학생 점수 평균 : " + ssm.avgScore()[1]);
		
		System.out.println();
		System.out.println("==성적 결과 출력==");
		for(int i = 0; i < ssm.printStudent().length; i++) {
			if(StudentController.CUT_LINE < students[i].getScore()) {
				System.out.println(students[i].getName() + "학생은 통과입니다.");
			}else {
				System.out.println(students[i].getName() + "학생은 재시험 대상입니다.");
			}
		}
	}
}
