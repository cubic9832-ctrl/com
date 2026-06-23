package com.kh.example.inherit2;

import java.util.Scanner;

public class PersonMenu {
	
	private Scanner sc = new Scanner(System.in);
	private PersonController pc = new PersonController();

	public void mainMenu() {
		Student[] stArr = pc.printStudent();
		Employee[] empArr = pc.printEmployee();
		int[] personCount = pc.personCount();
		
		while(true) {
		System.out.printf("학생은 최대 %d명까지 저장할 수 있습니다. \n", stArr.length);
		System.out.printf("현재 저장된 학생은 %d명입니다.\n", personCount[0]);
		System.out.printf("학생은 최대 %d명까지 저장할 수 있습니다.\n", empArr.length);
		System.out.printf("현재 저장된 사원은 %d명입니다.", personCount[1]);
		
		System.out.println("1. 학생 메뉴");
		System.out.println("2. 사원 메뉴");
		System.out.println("9. 끝내기");
		System.out.print("메뉴 번호 : ");
		int menuNum = sc.nextInt();
		
		switch(menuNum) {
		case 1:
		StudentMenu();
		break;
		
		case 2:
		employeeMenu();
		break;
		
		case 9:
		System.out.println("프로그램을 종료합니다");
		return;
		
		default:
		System.out.println("잘못된 입력입니다. 다시 입력하세요.");
		continue;
		}
	}
}
	
	public void StudentMenu() {
		
		System.out.println();
		System.out.println("1. 학생 추가");
		System.out.println("2. 학생 보기 ");
		System.out.println("9. 메인으로");
		System.out.print("메뉴 번호: ");
		
		int sel = sc.nextInt();
		
	}
	
	public void employeeMenu() {
		
		System.out.println();
		System.out.println("1. 사원 추가");
		System.out.println("2. 사원 보기 ");
		System.out.println("9. 메인으로");
		System.out.print("메뉴 번호: ");
		
		int sel = sc.nextInt();
		
	}
	
	public void insertStudent() {
		
	while(true) {	
		System.out.print("학생 이름 : ");
		String name = sc.next();
		
		System.out.print("학생 나이 : ");
		int age = sc.nextInt();
		
		System.out.print("학생 키 : ");
		Double height = sc.nextDouble();
		
		System.out.print("학생 몸무게 : ");
		Double weight = sc.nextDouble();
		
		System.out.print("학생 학년 : ");
		String grade = sc.next();
		
		System.out.print("학생 전공 : ");
		String major = sc.next();
		
		pc.insertStudent(name, age, age, age, age, major);
		
		int[] personCount = pc.personCount();
		
		if(personCount[0] >= 3) {
			System.out.println("학생을 담을 수 있는 공간이 꽉 찾기 때문에 학생 추가를 종료하고 학생 메뉴로 돌아갑니다.");
			return;
		}
		
		System.out.println("그만하시려면 N(또는 n), 이어하시려면 아무 키나 누르세요 : ");
		
		
		char an = sc.next().toLowerCase().charAt(0);
		if(an == 'n') break;
		}
	}
	
	public void printStudent() {
		
	}
	
	public void insertEmployee() {
		while(true) {	
			System.out.print("사원 이름 : ");
			String name = sc.next();
			
			System.out.print("사원 나이 : ");
			int age = sc.nextInt();
			
			System.out.print("사원 키 : ");
			Double height = sc.nextDouble();
			
			System.out.print("사원 몸무게 : ");
			Double weight = sc.nextDouble();
			
			System.out.print("사원 급여 : ");
			String salary = sc.next();
			
			System.out.print("사원 부서 : ");
			String dept = sc.next();
			
			pc.insertEmployee(name, age, age, age, age, dept);
			
			int[] personCount = pc.personCount();
			
			if(personCount[0] >= 3) {
				System.out.println("학생을 담을 수 있는 공간이 꽉 찾기 때문에 학생 추가를 종료하고 학생 메뉴로 돌아갑니다.");
				return;
			}
			
			System.out.println("그만하시려면 N(또는 n), 이어하시려면 아무 키나 누르세요 : ");
			
			
			char an = sc.next().toLowerCase().charAt(0);
			if(an == 'n') break;
			}
	}
	
	public void printEmployee() {
		
	}
}
