package com.kh.collection.set;

import java.util.Objects;

public class Human {
	
	@Override
	public int hashCode() {
		return Objects.hash(name, age);
	}

	private String name;
	private int age;
	
	public Human(String string, int i) {
		this.name = string;
		this.age = i;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	
	@Override
	public String toString() {
		return "Human [name=" + name + ", age=" + age + "]";
	}
	
	//Object의 equals를 재정의
	//객체 생성 시 객체 비교를 할 일이 있는 객체라면 equals를 재정의 해야 함.
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof Human) {
			Human h = (Human)obj;
			return this.name.equals(h.getName()) && this.age == h.getAge();
		}
		
		return super.equals(obj);
	} // 메서드가 여기서 끝나도록 중괄호 이동
}