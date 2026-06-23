package com.kh.example.inherit2;

public class PersonController {
	
	private Student[] s = new Student[3];
	private Employee[] e = new Employee[10];
	
	public int[] personCount() {
		int i = 0;
		for(i = 0; i < s.length; i ++) {
			if(s == null) {
				break;
			}
		}
		int j = 0;
		for(j = 0; j < e.length; j++) {
			if(e == null) {
				break;
			}
		}
		int[] countArr = {i, j};
		return countArr;
	}
	
	public void insertStudent(String name, int age, double height, double weight, int grade, String major) {
		for(int i = 0; i < s.length; i++) {
			if(s[i] == null) {
				s[i] = new Student(name, age, height, weight, grade, major);
				break;
			}
		}
	}
	
	public Student[] printStudent(){
		return s;
	}
	
	public void insertEmployee(String name, int age, double height, double weight, int grade, String major) {
		for(int i = 0; i < s.length; i++) {
			if(e[i] == null) {
				e[i] = new Employee(name, age, height, weight, grade, major);
				break;
			}
		}
	}
	
	public Employee[] printEmployee() {
		return e;
	}

}
