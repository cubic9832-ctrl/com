package com.kh.example.inherit;

import java.util.Scanner;

public class PointMenu {
	
private Scanner sc = new Scanner(System.in);
private CircleController cc = new CircleController();
private RectangleController rc = new RectangleController();

	public void mainMenu() {
		while(true) {
		System.out.println("==메뉴==");
		System.out.println("1. 원");
		System.out.println("2. 사각형");
		System.out.println("9. 끝내기");
		System.out.print("메뉴 번호 : ");
		int menuNum = sc.nextInt();
		
		switch(menuNum) {
		case 1:
			circleMenu();
			System.out.println();
			break;
		case 2:
			rectangleMenu();
			System.out.println();
			break;
		case 9:
			System.out.println("종료합니다.");
			return;
		default:
			System.out.println("잘못된 입력입니다. 다시 입력하세요.");
			System.out.println();
			continue;
			}
		}
	}

	public void circleMenu() {
		while(true) {
		System.out.println("==메뉴==");
		System.out.println("1. 원 둘레");
		System.out.println("2. 원 넓이");
		System.out.println("9. 메인으로");
		System.out.print("메뉴 번호 : ");
		int menuNum = sc.nextInt();
		
		switch(menuNum) {
		case 1:
			calcCircum();
			System.out.println();
			break;
		case 2:
			CircleArea();
			System.out.println();
			break;
		case 9:
			mainMenu();
			break;
		default:
			System.out.println("잘못된 입력입니다. 다시 입력하세요.");
			System.out.println();
			continue;
			}
		}
	}
	
	public void rectangleMenu() {
		while(true) {
			System.out.println("==메뉴==");
			System.out.println("1. 사각형 둘레");
			System.out.println("2. 사각형 넓이");
			System.out.println("9. 메인으로");
			System.out.print("메뉴 번호 : ");
			int menuNum = sc.nextInt();
			
			switch(menuNum) {
			case 1:
				calcPerimeter();
				System.out.println();
				break;
			case 2:
				calcRectArea();
				System.out.println();
				break;
			case 9:
				mainMenu();
				break;
			default:
				System.out.println("잘못된 입력입니다. 다시 입력하세요.");
				System.out.println();
				continue;
			}
		}
	}
	
	public void calcCircum() {
		System.out.print("x 좌표 : ");
		int x = sc.nextInt();
		
		System.out.print("y 좌표 : ");
		int y = sc.nextInt();
		
		System.out.print("반지름 : ");
		int radius = sc.nextInt();
		
		System.out.println(cc.calcCircum(x, y, radius));
	}
	public void CircleArea() {
		System.out.print("x 좌표 : ");
		int x = sc.nextInt();
		
		System.out.print("y 좌표 : ");
		int y = sc.nextInt();
		
		System.out.print("반지름 : ");
		int radius = sc.nextInt();
		
		System.out.println(cc.calcArea(x, y, radius));
	}
	
	public void calcPerimeter() {
		System.out.print("x 좌표 : ");
		int x = sc.nextInt();
		
		System.out.print("y 좌표 : ");
		int y = sc.nextInt();
		
		System.out.print("높이 : ");
		int height = sc.nextInt();
		
		System.out.print("너비 : ");
		int width = sc.nextInt();
		
		System.out.println(rc.calcPerimeter(x, y, height, width));
	}
	
	public void calcRectArea() {
		System.out.print("x 좌표 : ");
		int x = sc.nextInt();
		
		System.out.print("y 좌표 : ");
		int y = sc.nextInt();
		
		System.out.print("높이 : ");
		int height = sc.nextInt();
		
		System.out.print("너비 : ");
		int width = sc.nextInt();
		
		System.out.println(rc.calcArea(x, y, height, width));
	}

}
