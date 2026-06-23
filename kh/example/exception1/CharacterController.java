package com.kh.example.exception1;

public class CharacterController {

	public CharacterController() {
		super();
	}
	
	public int countAlpha(String s) throws CharCheckException {
		// 1. 만약 문자열에 공백(" ")이 포함되어 있다면 예외를 발생시킴 (의도 파악 후 수정)
		if (s.contains(" ")) {
			throw new CharCheckException("문자열에 공백이 포함되어 있습니다.");
		}
			
		int count = 0;
		
		for(int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
		
			// 2. && 우측에 ch를 생략하지 않고 정확하게 채워줍니다.
			if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')){
				count++;
			}
		}
		
		// 3. 0이 아니라 열심히 구한 count 변수를 반환합니다.
		return count;
	}
}