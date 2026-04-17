package com.StringLetterCount;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class PasswordCheck {
	
	List<String> checkPassword(List<String> passwords, int k) {
		List<String> res = new ArrayList<>();
		HashMap<String,Integer> map = new HashMap<>();
		
		for(int i=0; i<passwords.size(); i++) {
			if(map.containsKey(passwords.get(i))) {
				if(map.get(passwords.get(i)) < k) {
					res.add("ACCEPT");
				} else {
					res.add("REJECT");
				}
			//	map.put(passwords.get(i), map.get(passwords.get(i))+1);
			} else {
				map.put(passwords.get(i), 1);
				res.add("ACCEPT");
			}
		}
		System.out.println(map);
		return res;
		
	}

	public static void main(String[] args) {
		List<String> strList = Arrays.asList("abc", "pqr", "plmk", "abc", "pqr", "rstp");
		int k = 1;
		PasswordCheck p = new PasswordCheck();
		System.out.println(p.checkPassword(strList, k));
		
	}

}
