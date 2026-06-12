package com.example;

public class ReversedString {

	public static void main(String[] args) {
		String str = "Selenium";
		String reversed = "";
		char[] arr = str.toCharArray();
		for(int i = arr.length-1; i>=0;i--) {
			reversed = reversed + arr[i];
		}
       System.out.println(reversed);
	}

}
