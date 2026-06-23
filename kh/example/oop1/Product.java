package com.kh.example.oop1;

public class Product {
	
	//필드
	String pName;
	int price;
	String brand;
	
	public void information() {
		System.out.println("상품명 : " + pName);
		System.out.println("가격 : " + price);
		System.out.println("브랜드명 : " + brand);
	}
}
