package com.example;

import java.util.*;
//package com.example;

public class Palindrome {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter String to check palindrome :");
		String str = input.nextLine();
	//	String str = "Racecar";
		str = str.toLowerCase();
		char[] arr = str.toCharArray();
		String reversed = "";
		for(int i = arr.length-1; i>=0;i--) {
			reversed +=arr[i];
		}
      System.out.println(reversed);
      if(str.equals(reversed)) {
    	  System.out.println("Given string is Palindrom");
      }else {
    	  System.out.println("Not Palindrome");
      }
	}

}
