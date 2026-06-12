// Remove duplicates from the string and return in the same order
import java.util.*;
public class Re_Dupli_Str {

	public static void main(String[] args) {
		String str = "dabcadefg";
		String[] arr = str.split("");
		Arrays.stream(arr).distinct().forEach(System.out::print);

	}

}
