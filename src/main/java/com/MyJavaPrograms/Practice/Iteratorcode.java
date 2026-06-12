//Iterator : used to loop through collections, like ArrayList and HashSet.
import java.util.*;
public class Iteratorcode {

	public static void main(String[] args) {
	    List<String>  cars= new ArrayList<String>();
		cars.add("Volvo");
		cars.add("Ford");
		cars.add("Audi");
		cars.add("BMW");
		
		Iterator<String> it = cars.iterator();
		System.out.println(it.next());    //print first item
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
       List<Integer> numbers = new ArrayList<Integer>();
       numbers.add(12);
       numbers.add(8);
       numbers.add(2);
       numbers.add(23);
       System.out.println(numbers);
       Iterator<Integer> num = numbers.iterator();
       while(num.hasNext()) {
    	 Integer i = num.next();
    	 if(i<10) {
    		 num.remove();
    	 }
       }
       System.out.println(numbers);
	}

}
