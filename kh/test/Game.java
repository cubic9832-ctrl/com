package com.kh.test;

import java.util.Objects;
import java.util.Set;


public class Game {
	
	private String title;
	//장르가 여러 개일 수 있으므로 Set로 지정
	private Set<String> genre;
	//한국어 지원 여부 체크
	private boolean korean;
	private GamePrice gamePrice;
	
	public Game() {
		super();
	}
	
	public Game(String title, Set<String> genre, boolean korean, GamePrice gamePrice) {
		this.title = title;
		this.genre = genre;
		this.korean = korean;
		this.gamePrice = gamePrice;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Set<String> getGenre() {
		return genre;
	}

	public void setGenre(Set<String> genre) {
		this.genre = genre;
	}
	
	public boolean getKorean() {
		return korean;
	}

	public void setKorean(boolean korean) {
		this.korean = korean;
	}
	
	public GamePrice getGamePrice() {
		return gamePrice;
	}

	public void setGamePrice(GamePrice gamePrice) {
		this.gamePrice = gamePrice;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(title, genre);
	}

	@Override
	public boolean equals(Object obj) {
		if(obj instanceof Game) {
			Game g = (Game)obj;
			return this.title.equals(g.getTitle()) && this.genre.equals(g.getGenre());
		}
		return super.equals(obj);
	}
	
	@Override
	public String toString() {
		String Korean = this.korean ? "예" : "아니오";
	    return title + " (" + genre + ") " + "한글 지원: " + Korean + ", " + gamePrice.toString();
	}
	

}
