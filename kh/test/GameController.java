package com.kh.test;

import java.util.ArrayList;
import java.util.List;

public class GameController {
	
	private List<Game> list = new ArrayList<>();

	public int addList(Game game) {
		//list에 game이 들어간 게 참일 경우
		if(list.add(game)) {
			return 1;
		}else {
			return 0;
		}
	}
	
	public int addAtZero(Game game){
		if(game == null) {
			return 0;
		}
		//0번째 자리에 새로 입력한 game 입력
		list.add(0, game);
			return 1;
		}
	
	public List<Game> printAll(){
		return list;
	}
	
	public Game searchGmae(String title) {
		for(Game g : list) {
			if(g.getTitle().equals(title)) {
				return g;
			}
		}
		return null;
	}
	
	public List<String> searchGenre(String genre){
		//새로운 list를 만들어서 같은 장르를 가진 게임 타이틀 담기
		List<String> genreList = new ArrayList<>();
		
		//장르가 포함된 게임 목록 전부 return
		for(Game g : list) {
			if(g.getGenre().contains(genre)) {
				genreList.add(g.getTitle());
			}
		}
		return genreList;
	}
		
	public Game addGenre(String title, String genre){
	    for(Game g : list) {
	        if(g.getTitle().equals(title)) {
	            g.getGenre().add(genre); 
	            return g;                
	        }
	    }
	    return null; 
	}

	public Game removeGenre(String title, String genre){
	    for(Game g : list) {
	        if(g.getTitle().equals(title)) {
	            if(g.getGenre().remove(genre)) {
	            	return g;
	            }
	            return null; 
	        }
	    }
	    return null;
	}
	
	public Game removeGame(String title) {
		//리스트에 담긴 i번째 게임 이름 제거
		for(int i = 0; i < list.size(); i++) {
			if(list.get(i).getTitle().equals(title)) {
				Game removedGame = list.get(i);
				list.remove(i);
				return removedGame;
			}
		}
		return null;
	}
	
	public Game changePrice(String title, GamePrice newPriceInfo) {
	    for (Game g : list) {
	        if (g.getTitle().equals(title)) {
	            g.setGamePrice(newPriceInfo);
	            return g;
	        }
	    }
	    return null;
	}

	public Game changeKorean(String title, boolean newKorean) {
	    for (Game g : list) {
	        if (g.getTitle().equals(title)) {
	            g.setKorean(newKorean);
	            return g;
	        }
	    }
	    return null;
	}
	
	}


