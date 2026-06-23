package com.kh.collection.list;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Run {

	
	/*
	  	컬렉션
	  	자료 구조 개념이 내장되어 있는 인터페이스로 자바에서 기본 제공.
	  	
	  	-자료 구조 : 데이터를 효율적으로 관리(추가, 조회, 수정, 삭제, 정렬)할 수 있도록 해주는 구조.
	 */
	public static void main(String[] args) {
		// List(순서 O, 중복값 허용)
		// ArrayList(배열 기반), LinkedList(노드 기반), Vector, Stack(Vector 기반 FILO)
		
		List list = new ArrayList(); //제네릭 설정 안 했으므로 자료 타입은 Object
		System.out.println(list); //[] 빈 배열의 형태로 출력 -> toString()이 오버라이딩 되어 있다.
		
		//1. add(E e) : 자료 구조 끝에 전달된 데이터를 추가
		list.add(new Human("이무진", 25));
		list.add(new String("")); //여러 타입을 저장할 수 있음.
		list.add(new Human("이창섭", 30));
		list.add(new Human("임재현", 29));
		
		System.out.println(list.toString()); //list를 출력하면 각 요소의 toString()를 활용해서
		
		//지정된 크기보다 많이 추가해도 에러 발생 x, 장점 1 크기 제약 x
		//다양한 타입의 데이터를 담을 수 있음. 장점2 여러 타입 보관 가능
		
		//2. add(int index, E e): 직접 인덱스를 지정해서 해당 위치에 데이터를 추가
		list.add(1, new Human("최지원", 20));
		System.out.println(list);
		
		//3. remove(int index) : 해당 인덱스 위치의 데이터를 삭제
		list.remove(1);
		System.out.println(list);
		
		//4. remove(E e) : 객체를 직접 지정해서 삭제
		// [오류 수정] 순수 String인 "이무진"은 리스트에 없으므로 Human 객체 생성해서 지워야 정상 삭제됩니다.
		list.remove(new Human("이무진", 25));
		System.out.println(list); // Human("이무진", 25) 정상 삭제
		
		list.remove(new Human("이무진", 25));
		System.out.println(list);
		
		//5.set(int index, E e) : 해당 인덱스의 값을 전달받은 e객체로 덮어씌움.
		
		//6. size(): 리스트의 길이를 반환
	
		//7. get(int index): 해당 인덱스의 요소를 반환
		System.out.println(list.get(1));
		
		//8. addAll(Collection c) 컬렉션을 구현하는 모든 자료 구조는 통째로 뒤에 추가 가능
		List sub = new ArrayList();
		sub.add(new Human("이창섭", 30));
		sub.add(new Human("임재현", 27));
		list.addAll(sub);
		System.out.println(list);
		
		//9. isEmpty(): boolean -> 컬렉션이 비어있는지 확인
		System.out.println(list.isEmpty());
		
		//10. clear() : 컬렉션의 모든 요소를 삭제
		//list.clear();
		//System.out.println(list.isEmpty());
		//System.out.println(list);
		
		//리스트 전체 접근 방법
		for(int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
		for(Object ob : list) {
			System.out.println(ob);
		}
		
		//Stack
		Stack<String> st = new Stack<>();
		
		//push() 데이터 추가
		st.push("첫번째");
		st.push("두번째");
		st.push("세번째");
		
		System.out.println(st);
		
		//peek(): 맨 위에 데이터 확인
		System.out.println(st.peek());
		
		//pop() : 데이터 꺼낸다.
		String data = st.pop();
		System.out.println(data);
		System.out.println(st);
		
		//search(E e) : 데이터 검색 후 존재하면 위치 반환()
		st.push("세 번째");
		System.out.println(st.search("첫 번쨰"));
		
		//stack 전체 꺼내기
		while(!st.isEmpty()) {
			System.out.println(st.pop());
		}
	}
		
}