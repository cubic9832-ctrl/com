package com.kh.example.poly1;

public class AnimalManager {
	
	public static void main(String[] args) {
		
		Animal[] ani = new Animal[5];
		
		ani[0] = new Dog("바둑이", 5, "진돗개");
		ani[1] = new Cat("나비", 3, "검정색");
		ani[2] = new Dog("누렁이", 2, "삽살개");
		ani[3] = new Dog("멍멍이", 6, "진돗개");
		ani[4] = new Cat("해피", 1 , "흰색");
		
		
		for(int i = 0; i < ani.length; i++) {
			if(ani[i] instanceof Dog) {
				Dog d = (Dog) ani[i];
				d.speak();
				System.out.printf("이 개의 견종은 %s입니다.", d.getBreed());
			}else if(ani[i] instanceof Cat) {
				Cat c = (Cat) ani[i];
				c.speak();
				System.out.printf("이 고양이의 색상은 %s입니다.", c.getColor());
			}
			System.out.println();
		}
	}

}
