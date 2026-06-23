package com.kh.example.oop4;

public class SquareController {
	
	Shape s = new Shape();
	
	double calcPerimeter(double height, double width) {
		Shape s = new Shape(4, height, width);
		return s.getWidth()*2 + s.getHeight()*2;
	}
	
	double calcArea(double height, double width) {
		Shape s = new Shape(4, height, width);
		return s.getWidth() * s.getHeight();
	}
	
	void paintColor(String color) {
		s.setColor(color);
	}
	
	String print(){
		return "사각형 " + s.information();
	}
}


