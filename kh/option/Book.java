package com.kh.option;

/*
 * 정보 은닉 : 객체 내의 정보를 의도와 다르게 변경하는 것을 막기 위해
 * 직접 접근을 막고 메서드를 통한 접근 방식을 사용하는 것.
 * 
 * 직접 접근을 막는 방법 = 접근 제한자를 사용하는 것
 * 접근 제한자 : 클래스, 필드, 메서드 등 구성 요소의 접근 범위를 제한하는 키워드
 * 
 * public > protected > default > private
 * 
 * public : 어디서든 접근 가능
 * protected : 같은 패키지 + 상속 관계에 있는 경우 
 * default : 같은 패키지
 * private : 오직 클래스 내에서만 접근 가능
 * */



public class Book {
	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getPublisher() {
		return publisher;
	}


	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}


	public String getAuthor() {
		return author;
	}


	public void setAuthor(String author) {
		this.author = author;
	}


	public int getPrice() {
		return price;
	}


	public void setPrice(int price) {
		if(price < 0 || 1 < discountRate) {
			price = 0;
			return;
		}
			
		this.price = price;
	}


	public double getDiscountRate() {
		return discountRate;
	}


	public void setDiscountRate(double discountRate) {
		this.discountRate = discountRate;
	}

	//필드(private)
	String title;
	String publisher;
	String author;
	int price;
	double discountRate;
	
	public Book() {
		super();
	}
	
	
	public Book(String title, String publisher, String author) {
		this(title, publisher, author, 0, 0);
	}
	
	public Book(String title, String publisher, String author, int price, double discountRate) {
		super();
		this.title = title;
		this.publisher = publisher;
		this.author = author;
		this.price = price;
		this.discountRate = discountRate;
	}
	
	void inform() {
	     System.out.println("제목 : " + title);
	     System.out.println("출판사 : " + publisher);
	     System.out.println("저자 : " + author);
	     System.out.println("가격 : " + price);
	     System.out.println("할인율 : " + discountRate);
	     System.out.println();
	}

}
