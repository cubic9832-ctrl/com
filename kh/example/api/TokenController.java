package com.kh.example.api;

import java.util.Scanner;
import java.util.StringTokenizer;

public class TokenController {
	
	TokenController(){
		super();
	}
	
	//띄어쓰기 제거 후 문자열 반환
	public static String afterToken(String str){
		StringTokenizer tokenizer = new StringTokenizer(str, " ");
		
		StringBuilder result = new StringBuilder();
		
		while(tokenizer.hasMoreElements()) {
			result.append(tokenizer.nextToken());
		}
		
		return result.toString();
	}
	
	public String firstCap(String input) {
		String result = input.toUpperCase().charAt(0) + "";
		return result + input.substring(1); 
	}
	
	public int findChar(String input, char one) {
		int count = 0;
		
		for(int i = 0; i < input.length(); i++) {
			if(input.charAt(i) == one) {
				count++;
			}
		}
		return count;
	}
}
