//Hashset - collection of unique items (add, remove,contains,size
import java.util.*;
public class hasgsetcode {
	public static void main(String[] args) {
 HashSet<String> cars = new HashSet<String>();
    cars.add("Volvo");
    cars.add("Ford");
    cars.add("BMW");
    cars.add("Audi");
    cars.add("BMW");
    System.out.println(cars);
    System.out.println(cars.contains("Audi"));
    cars.remove("Audi");
    System.out.println(cars);
    System.out.println(cars.size());
    cars.clear();
    System.out.println(cars);
    
    HashSet<Integer> numbers = new HashSet<Integer>();
    numbers.add(4);
    numbers.add(7);
    numbers.add(8);
    System.out.println(numbers);
    // Show which numbers between 1 and 10 are in the set
    for(int i = 1; i <= 10; i++) {
      if(numbers.contains(i)) {
        System.out.println(i + " was found in the set.");
      } else {
        System.out.println(i + " was not found in the set.");
      }
}
}
}