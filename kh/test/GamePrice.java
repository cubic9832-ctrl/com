package com.kh.test;

import java.util.HashMap;
import java.util.Map;

public class GamePrice {
	
	private Map<String, Object> priceMap = new HashMap<>();
	
	public GamePrice() {
		super();
	}
	
	public GamePrice(int price, double discountRate) {
		this.priceMap.put("price", price);
		this.priceMap.put("discountRate", discountRate);
	}
	
	public Map<String, Object> getPriceMap(){
		return priceMap;
	}

	@Override
	public String toString() {
		int originPrice = (int)priceMap.get("price");
		double mapDiscount = (double)priceMap.get("discountRate");
		
		// 할인율, 최종 가격은 정수로 표현
		return "정가 : " + originPrice + "원, 할인율 : (" + (int)(mapDiscount * 100) + "%), 최종 가격 : " + (int)(originPrice * (1 - mapDiscount)) + "원";
	}
}
