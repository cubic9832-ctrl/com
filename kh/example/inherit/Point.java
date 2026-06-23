package com.kh.example.inherit;

public class Point {
	
	private int x;
	private int y;
	
	public Point(){
		super();
	}
	
	public Point(int x, int y){
		super();
		this.x = x;
		this.y = y;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}
	
	//객체의 필드 정보를 반환하는 함수
	public String toString() {
		return this.x + ", " + this.y;
	}
	

}
