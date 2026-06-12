package com.example;

import java.util.*;

public class Countoccurance {

	public static void main(String[] args) {
		String str = "Programming";
		char[] arr = str.toCharArray();
		Map<Character, Integer> map = new HashMap<>();
		for(char c :arr) {
		map.put(c,map.getOrDefault(c,0)+1);
		}
		for(char val : map.keySet()) {
			System.out.println("Character :"+ val+", Occurance :"+map.get(val));
		}
	}

}
