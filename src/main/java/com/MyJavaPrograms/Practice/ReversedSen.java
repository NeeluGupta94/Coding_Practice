package com.example;

public class ReversedSen {

	public static void main(String[] args) {
		String Sen = "I love selenium";
		String[] arr = Sen.split(" ");
		String reversed = "";
		for(int i=arr.length-1;i>=0;i--) {
			reversed =  reversed + arr[i] + " ";
		}
		
         System.out.println(reversed);
	}

}
