package com.kh.objectarray;

public class Book {
	//필드
	private String title;
	private String genre;
	private String author;
	private int maxPage;
	public String getTitle() {
		return title;
	}
	
	public Book(String title, String genre, String author, int maxPage) {
	    this.title = title;
	    this.genre = genre;
	    this.author = author;
	    this.maxPage = maxPage;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public int getMaxPage() {
		return maxPage;
	}
	public void setMaxPage(int maxPage) {
		this.maxPage = maxPage;
	}
	
	public String toString() {
		return "Book [" + title + ", " + genre + "," + author + ", " + maxPage + "]";
	}
}

	//메서드
