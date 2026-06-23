package com.kh.generic;

public class Run {
	
	/*
	  	제네릭
	  	제네릭을 사용하지 않고 Object 같은 넓은 범위를 수용할 수 있는 타입을 사용 시 -> 형변환 필요, 런타임 오류....
	  	클래스나 메서드가 사용할 데이터 타입을 컴파일 시점에 지정할 수 있도록 지원하는 문법 -> 매개 타입
	  	"필드, 메서드의 타입을 객체 생성 시 전달받아 사용한다"
	 */

	public static void main(String[] args) {
		Box aBox = new Box<>();
		aBox.setValue(10);
		int num = Integer.parseInt((String)aBox.getValue());
		System.out.println(num);
		
		Box<Integer> iBox = new Box<>();
		//iBox.setValue("10"); 매개 타입을 Integer로 전달했기 때문에 String 전달 불가
		iBox.setValue(100);
		int num2 = iBox.getValue();	
		}

}
