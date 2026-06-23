package com.kh.example.oop4;

import java.util.Scanner;

public class ShapeMenu {
	
	Scanner sc = new Scanner(System.in);
	SquareController scr = new SquareController();
	TriangleController tc = new TriangleController();
	int menuNum = 0;
	
	
	void inputMenu() {
		while(true) {
			System.out.println("3. 삼각형");
			System.out.println("4. 사각형");
			System.out.println("9. 프로그램 종료");
			System.out.print("메뉴 번호 : ");
			menuNum = sc.nextInt();
			if(menuNum == 3) {
				triangleMenu();
			}else if(menuNum == 4) {
				squareMenu();
			}else if(menuNum == 9) {
				return;
			}else {
				System.out.print("잘못된 번호입니다. 다시 입력하세요.");
			}
		}
		}
	
	
	void triangleMenu() {
		while(true) {
			System.out.println("1. 삼각형 면적");
			System.out.println("2. 삼각형 색칠");
			System.out.println("3. 삼각형 정보");
			System.out.println("9. 메인으로");
			System.out.print("메뉴 번호 : ");
			menuNum = sc.nextInt();
			
			if(menuNum == 1) {
				inputSize(3, menuNum);
			}else if(menuNum == 2) {
				System.out.print("색깔을 입력하세요 : ");
				String color = sc.next();
				tc.paintColor(color);
			}else if(menuNum == 3) {
				String inf = tc.print();
				System.out.println(inf);
			}else if(menuNum == 9){
				return;
			}else {
				System.out.print("잘못된 번호입니다. 다시 입력하세요.");
			}
		}
	}
	
	void squareMenu() {
		while(true) {
			System.out.println("1. 사각형 둘레");
			System.out.println("2. 사각형 면적");
			System.out.println("3. 사각형 색칠");
			System.out.println("4. 사각형 정보");
			System.out.println("9. 메인으로");
			System.out.print("메뉴 번호 : ");
			menuNum = sc.nextInt();
			
			if(menuNum == 1) {
				System.out.print("높이 : ");
				double height = sc.nextDouble();
				System.out.print("너비 : ");
				double width = sc.nextDouble();
				double perimeter = scr.calcPerimeter(height, width);
				System.out.print("사각형 둘레 : " + perimeter);
			}else if(menuNum == 2) {
				inputSize(4, menuNum);
			}else if(menuNum == 3) {
				System.out.print("색깔을 입력하세요 : ");
				String color = sc.next();
				scr.paintColor(color);
			}else if(menuNum == 4) {
				String inf = scr.print();
				System.out.println(inf);
			}else if(menuNum == 9){
				return;
			}else {
				System.out.print("잘못된 번호입니다. 다시 입력하세요.");
			}
		}
	}
	
	void inputSize(int type, int menuNum) {
		if(type == 4) {
			System.out.print("높이 : ");
			double height = sc.nextDouble();
			System.out.print("너비 : ");
			double width = sc.nextDouble();
			double area = scr.calcArea(height, width);
			System.out.print("사각형 면적 : " + area);
		}else if(type == 3) {
			System.out.print("높이 : ");
			double height = sc.nextDouble();
			System.out.print("너비 : ");
			double width = sc.nextDouble();
			double area = tc.calcArea(height, width);
			System.out.print("삼각형 면적 : " + area);
		}
			
		
	}
	
	void printInformation(int type) {
		if(type == 3) {
		String inf = tc.print();
		System.out.println(inf);
		}else if(type == 4) {
		String inf = scr.print();
		System.out.println(inf);
		}
	}
}
