package com.example;
import java.util.*;
public class CountOccuranceSet {

	public static void main(String[] args) {
		String str = "Programming";
		char[] arr = str.toCharArray(); 
		Set<Character> set = new HashSet<>();
		Set<Character> duplicate = new HashSet<>();
		for(char c : arr) {
			if (!set.add(c)) {
				duplicate.add(c);
			}
		}
		System.out.println(duplicate);
	}

}
