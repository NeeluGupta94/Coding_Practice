//Arraylist ---------add, remove,get,set,remove,clear, size (resizable unlike builtin array)
//Iterator : used to loop through collections, like ArrayList and HashSet.
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
public class Arraylistcode {

	public static void main(String[] args) {
	ArrayList<String>  cars= new ArrayList<String>();
	cars.add("Volvo");
	cars.add("Ford");
	cars.add("Audi");
	cars.add("BMW");
	for(int i =0; i<cars.size();i++) {                          //for loop
		System.out.println(cars.get(i));                         
	}
	System.out.println(cars);
	Collections.sort(cars);                             //sorting using Collections class
	
	for(String j : cars) {                             // for each loop
		System.out.println(j);
	}
	System.out.println(cars);
	
	Iterator<String> it = cars.iterator();           //Iterator
	System.out.println(it.next());
	
	cars.remove(0);
	System.out.println(cars);
	System.out.println(cars.get(0));
	cars.clear();
	System.out.println(cars);
	cars.add(0, "Mazda");
	System.out.println(cars);
	cars.set(0, "BMW");
	System.out.println(cars);
	System.out.println(cars.size());
	}

}
