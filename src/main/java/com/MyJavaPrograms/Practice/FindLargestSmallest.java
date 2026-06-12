package com.example;

public class FindLargestSmallest {

	public static void main(String[] args) {
		int[] arr = {1,5,2,13,3,25,8};
	     int largest = arr[0];
	     int smallest = arr[0];
	     for(int i = 0; i<=arr.length-1;i++) {
	    	 if(arr[i]>largest) {
	    		 largest = arr[i];
	    	 }
	    	 if(arr[i]<smallest) {
	    		 smallest = arr[i];
	    	 }
	     }
     System.out.println("Largest number : " + largest + ", Smallest number : " + smallest);
	}

}
