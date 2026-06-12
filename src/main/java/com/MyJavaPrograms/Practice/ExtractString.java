import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
public class ExtractString{
	public static void main(String[] args) {
		String line= " Neelu Welcome to page ";
		String[] arr = line.toLowerCase().trim().split(" ");
		Arrays.stream(arr).forEach(System.out::println);
		System.out.println(Arrays.stream(arr).collect(Collectors.joining(" ")));
	String answer =	Arrays.stream(arr).max(Comparator.comparing(String::length)).orElse(" ");
	System.out.println(answer);
		for(int i =0; i<arr.length;i++) {
			if(arr[i].equals("Neelu")) {
				System.out.println("Index value for Neelu "+i );
				if(line.contains("Neelu")) {
				    System.out.println("Neelu is present");
				}
			}
		}
		System.out.println(System.getProperty("file.separator"));
		System.out.println(System.getProperty("os.name"));
		System.out.println(System.getProperty("os.version"));
		System.out.println(System.getProperty("os.arch"));
		System.out.println(System.getProperty("os.name"));
		System.out.println(System.getProperty("browser"));
		
	}
}

