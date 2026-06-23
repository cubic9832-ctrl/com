package com.kh.test;

import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class GameInfo {
	
	private Scanner sc = new Scanner(System.in);
	private GameController gc = new GameController();
	
	public void mainMenu() {
		
		while(true) {
			System.out.println("====게임 정보 관리자====");
			System.out.println("1. 마지막 위치에 게임 정보 추가");
			System.out.println("2. 첫 위치에 게임 정보 추가");
			System.out.println("3. 전체 게임 목록 출력");
			System.out.println("4. 특정 게임 정보 검색");
			System.out.println("5. 장르별 게임 검색");
			System.out.println("6. 특정 게임 정보 삭제");
			System.out.println("7. 특정 게임 정보 수정");
			System.out.println("0. 종료");
			
			int sel = sc.nextInt();
			sc.nextLine();
			
			switch(sel) {
			case 1: addList(); break;
			case 2: addAtZero(); break;
			case 3: printAll(); break;
			case 4: searchGame(); break;
			case 5: searchGenre(); break;
			case 6: removeGame(); break;
			case 7: setGame(); break;
			case 0: return;
			default: 
				System.out.println("잘못된 입력입니다. 다시 입력하세요.");
			}
		}
		
	}
	
	public void addList() {
		System.out.println("====마지막 위치에 게임 정보 추가====");
		
		Set<String> genres = new HashSet<>();
		
		System.out.print("게임 이름 : ");
		String title = sc.nextLine();
		
		while(true) {
			System.out.print("장르명(그만 입력하려면 x 입력) : ");
			String genre = sc.nextLine();	
			if(genre.equals("x") || genre.equals("X")) {
				//장르명을 입력하지 않았을 경우 방지
				if(genres.isEmpty()) {
		            System.out.println("게임에는 반드시 하나 이상의 장르가 있어야 합니다.");
		            continue; 
		        }
				break;
			}
			//입력칸이 비어있지 않은 경우 장르 추가
			if(!genre.isEmpty()) {
				genres.add(genre);
			}
		} 
		
		System.out.print("정가 : ");
		int price = sc.nextInt();
		
		System.out.print("할인율(소수점 입력) : ");
		double discountRate = sc.nextDouble();
		
		System.out.print("한글 지원 여부(true/false 입력) : ");
		boolean korean = sc.nextBoolean();
		sc.nextLine();
		
		GamePrice priceInfo = new GamePrice(price, discountRate);
	    Game g = new Game(title, genres, korean, priceInfo);
	    
	    int result = gc.addList(g);
	    
	    System.out.println(result == 1 ? "추가 성공" : "추가 실패");
	}
	
	
	
	public void addAtZero() {
	System.out.println("====첫 위치에 게임 정보 추가====");
		
		Set<String> genres = new HashSet<>();
		
		System.out.print("게임 이름 : ");
		String title = sc.nextLine();
		
		while(true) {
			System.out.print("장르명(그만 입력하려면 x 입력) : ");
			String genre = sc.nextLine();	
			if(genre.equals("x") || genre.equals("X")) {
				//장르명을 입력하지 않았을 경우 방지
				if(genres.isEmpty()) {
		            System.out.println("게임에는 반드시 하나 이상의 장르가 있어야 합니다.");
		            continue; 
		        }
				break;
			}
			//입력칸이 비어있지 않은 경우 장르 추가
			if(!genre.isEmpty()) {
				genres.add(genre);
			}
		} 
		
		System.out.print("정가 : ");
		int price = sc.nextInt();
		
		System.out.print("할인율(소수점 입력) : ");
		double discountRate = sc.nextDouble();
		
		System.out.print("한글 지원 여부(true/false 입력) : ");
		boolean korean = sc.nextBoolean();
		sc.nextLine();
		
		GamePrice priceInfo = new GamePrice(price, discountRate);
	    Game g = new Game(title, genres, korean, priceInfo);
	    
	    int result = gc.addAtZero(g);
	    
	    System.out.println(result == 1 ? "추가 성공" : "추가 실패");
	}
	
	public void printAll() {
		System.out.println("====전체 게임 목록 출력====");
		List<Game> list = gc.printAll();
		//줄바꿈으로 리스트 목록 꺼내기
		for(Game g : list) {
			System.out.println(g);
		}
	}
	
	public void searchGame() {
		System.out.println("====특정 게임 검색====");
		System.out.print("검색할 게임 이름 : ");
		String title = sc.nextLine();
		Game g = gc.searchGmae(title);
		
		if(g == null) {
			System.out.println("해당하는 게임이 존재하지 않습니다.");
		}else {
			System.out.println("검색한 게임은" + g + "입니다.");
		}
	}
	
	public void searchGenre() {
		System.out.println("====장르별 검색====");
		System.out.print("검색할 장르 이름 : ");
		String genre = sc.nextLine();
		List<String> g = gc.searchGenre(genre);
		
		if(g.isEmpty()) {
			System.out.println("해당하는 장르의 게임이 존재하지 않습니다.");
		}else {
			System.out.println("해당 장르의 게임들은" + g + "입니다.");
		}
	}
	
	public void removeGame() {
		System.out.println("====특정 게임 삭제====");
		System.out.print("삭제할 게임 이름 : ");
		String title = sc.nextLine();
		Game g = gc.removeGame(title);
		
		if(g == null) {
			System.out.println("해당하는 게임이 존재하지 않습니다.");
		}else {
			System.out.println( g + "을(를) 삭제했습니다.");
		}
	}
	
	public void setGame() {
		System.out.println("====특정 게임 정보 수정====");
		System.out.print("정보를 수정할 게임 이름 : ");
		String title = sc.nextLine();
		
		//입력한 이름과 동일한 이름을 지닌 게임 탐색
		Game g = gc.searchGmae(title);
		if(g == null) {
			System.out.println("해당 게임이 존재하지 않습니다.");
			return;
		}
		
		System.out.print("현재 정보 : ");
		System.out.println(g.toString());
		
		while(true) {
			System.out.println("1. 게임 이름 수정 ");
			System.out.println("2. 장르 정보 추가");
			System.out.println("3. 장르 정보 삭제");
			System.out.println("4. 게임 가격 정보 수정");
			System.out.println("5. 한글화 여부 정보 수정");
			System.out.println("0. 메인 메뉴로 돌아가기");
			int sel = sc.nextInt();
			sc.nextLine();
			
			switch(sel) {
			case 1: 
				System.out.print("바꿀 이름을 입력하세요 : ");
				String newTitle = sc.nextLine();
				
				g.setTitle(newTitle);
				title = newTitle;
				System.out.println("게임 이름이 " + newTitle + "로 수정되었습니다.");
				break;
			case 2: 
				System.out.print("추가할 장르를 입력하세요 : ");
				String newGenre = sc.nextLine();
				
				Game addG = gc.addGenre(title, newGenre);
                if (addG != null) {
                    System.out.println("새로운 게임 장르 [" + newGenre + "]이(가) 추가되었습니다.");
                } else {
                    System.out.println("장르 추가에 실패했습니다.");
                }
                break;
			case 3: 
				while(true) {
				System.out.print("삭제할 장르를 입력하세요 : ");
				String removeGenre = sc.nextLine();
				
				Game removeG = gc.removeGenre(title, removeGenre);
                if(removeG != null) {
                    System.out.println("기존 게임 장르 [" + removeGenre + "]이(가) 제거되었습니다.");
                    break; 
                } else {
                    System.out.println("잘못된 입력(없는 장르)입니다. 다시 입력하세요.");
                }
            }
            break;
			case 4: 
				System.out.print("새 가격 정보를 입력하세요 : "); 
				int price = sc.nextInt();
				System.out.print("새 할인율을 입력하세요(소수점) : ");
				double discountRate = sc.nextDouble();
				sc.nextLine();
				
				GamePrice PriceInfo = new GamePrice(price, discountRate);
				Game newPrice = gc.changePrice(title, PriceInfo);
				
				if (newPrice != null) {
                    System.out.println("가격 정보가 성공적으로 수정되었습니다.");
                } else {
                    System.out.println("가격 정보 수정에 실패했습니다.");
                }
                break;
			case 5: 
				System.out.println("1. 한글 지원 게임으로 정보 수정하기");
				System.out.println("2. 한글 미지원 게임으로 정보 수정하기");
                System.out.print("숫자 입력 : ");
                int KoreanSel = sc.nextInt();
                sc.nextLine(); 
                
                boolean newKorean = (KoreanSel == 1); 
                Game koreanInfo = gc.changeKorean(title, newKorean);
                
                if (koreanInfo != null) {
                    System.out.println("한글화 여부가 성공적으로 수정되었습니다.");
                } else {
                    System.out.println("한글화 여부 수정에 실패했습니다.");
                }
                break;
			case 0: 
				return;
			default:
				System.out.println("잘못된 입력입니다. 다시 입력하세요.");
			}
		}
		
	}
}
