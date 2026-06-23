package com.kh.generic;

// <T>: T라고 우선 쓴 다음 객체 생성 시에 타입을 정하겠다.
public class Box<T> {
	
	private T value;
	private T[] arr;
	private int num;
	
	Box(){
		super();
	}

	public T getValue() {
		return value;
	}

	public void setValue(T value) {
		this.value = value;
	}

	public T[] getArr() {
		return arr;
	}

	public void setArr(T[] arr) {
		this.arr = arr;
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	
	
}
