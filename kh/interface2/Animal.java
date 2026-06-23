package com.kh.interface2;

//추상 클래스
public abstract class Animal {
	/*public static final*/

		public void breathe() {
			System.out.println("숨을 쉰다~");
		}
		//추상 메서드
		public abstract void speak();
}
