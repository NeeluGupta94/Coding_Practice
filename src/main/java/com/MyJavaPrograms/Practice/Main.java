import java.util.*;

public class Main {
    public static void main(String[] args) {
      String sentence = "I Love Selenium and Java";
      String[] arr = sentence.split(" ");
      System.out.println(Arrays.toString(arr));
      String reversed = "";
      for(int i=arr.length-1; i>=0; i--) {
    	  reversed = reversed + arr[i]+ " ";
      }
      System.out.println(reversed);
      int[] arr1 = new int[5];                  //Empty array of size 5
      Arrays.fill(arr1,2);
      System.out.println(Arrays.toString(arr1));
      int[] arr2 = {5,2,3,4,1};
      Arrays.sort(arr2);  //sorting the array
      int index = Arrays.binarySearch(arr2, 5);         //Binary Search using sorted array
      System.out.println(index);
      System.out.println(Arrays.toString(arr2));
      System.out.println(Arrays.equals(arr1, arr2));      //compare to array
      Integer[] nums = {11,12,13,14,15};
      List<Integer> list = new ArrayList<>(Arrays.asList(nums));             //Arrays.asList does not work with premitive array and this is fixed size list(can not add/remove element not a arraylist)
      System.out.println(list.contains(15));              //contains method suing list
      System.out.println(list.size());
      list.add(16);
      for(int var : list) {
    	  System.out.println(var);
      }
    }
}