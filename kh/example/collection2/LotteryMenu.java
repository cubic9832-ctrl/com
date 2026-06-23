package com.kh.example.collection2;

import java.util.Scanner;

public class LotteryMenu {
	
	Scanner sc = new Scanner(System.in);
	LotteryController lc = new LotteryController();
	
	public void mainMenu() {
		while(true) {
			System.out.println("========== KH 추첨 프로그램 =========="); 
			System.out.println("1. 추첨 대상 추가");
			System.out.println("2. 추첨 대상 삭제");	
			System.out.println("3. 당첨 대상 확인");	
			System.out.println("4. 정렬된 당첨 대상 확인");	
			System.out.println("5. 당첨 대상 확인");	
			System.out.println("9. 종료 ");	
			
			int menuNum = sc.nextInt();
			switch(menuNum) {
			case 1: insertObject(); break;
			case 2: deleteObject(); break;
			case 3: winObject(); break;
			case 4: sortedWinObject(); break;
			case 5: searchWinner(); break;
			case 9: System.out.println("프로그램 종료."); return;
			default:
				System.out.println("잘못된 번호입니다. 다시 입력하세요.");
			continue;
			}
		}
	}
	
	public void insertObject() {
		System.out.println("추가할 인원 수 : ");
		int num = sc.nextInt();
		sc.nextLine();
		
		for(int i = 0; i < num; i++) {
			System.out.println("이름 입력 : ");
			String name = sc.nextLine();
		
			System.out.println("전화번호 입력 : ");
			String phone = sc.nextLine();
			
			boolean isInsert = lc.insertObject(new Lottery(name, phone));
					
		}
	}
	
	public void deleteObject() {
		
	}
	
	public void winObject() {
		
	}
	
	public void sortedWinObject() {
		
	}
	
	public void searchWinner() {
		
	}

}
