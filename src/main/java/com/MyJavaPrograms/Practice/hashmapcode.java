//Hashmap - put, get, remove, clear, size
import java.util.*;
public class hashmapcode {

	public static void main(String[] args) {
		Map<String, String> capital = new HashMap<>();
		capital.put("UP", "Lucknow");
		capital.put("MP", "Bhopal");
		capital.put("Bangalore", "Karnataka");
		capital.put("India", "New Delhi");
		capital.put("Bihar", "Patna");
		System.out.println(capital);
		System.out.println(capital.get("UP"));
        capital.remove("UP");
        System.out.println(capital);
        for (String i : capital.keySet()) {                 //for each loop for keyset
        	System.out.println("Keys :"+ i + ", Values :" + capital.get(i));
        }
        for (String j : capital.values()) {                      //for each loop for values
        	System.out.println(j);
        }
	}

}
