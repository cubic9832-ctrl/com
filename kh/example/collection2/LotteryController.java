package com.kh.example.collection2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class LotteryController {
	
	private HashSet<Lottery> lottery = new HashSet<>();
	private HashSet<Lottery> win = new HashSet<>();

	public boolean insertObject(Lottery l) {
		return lottery.add(l);
	}
	
	public boolean deleteObject(Lottery l) {
		win.remove(l);
		return lottery.remove(l);
	
	}
	
	public HashSet<Lottery> winObject(){
	
		if(lottery.size() < 4) {
			win.addAll(lottery);
			return win;
		}
		
		win.retainAll(lottery);
	
		if(win.size() < 4) {
			List<Lottery> pool = new ArrayList<>(lottery);
			Collections.shuffle(pool);
			
			for(Lottery candidate : pool) {
				if(win.size() == 4) {
					break;
				}
				
				win.add(candidate);
			}
		}
		return win;
	}
	
}