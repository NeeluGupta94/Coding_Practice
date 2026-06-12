import java.util.*;
public class FinlongStr {

	public static void main(String[] args) {
		String s = "I am learning Stream API in Java";
		String[] arr = s.split(" ");
		String output = Arrays.stream(arr).max(Comparator.comparing(String::length)).get();
		System.out.println(output);
		

	}

}
