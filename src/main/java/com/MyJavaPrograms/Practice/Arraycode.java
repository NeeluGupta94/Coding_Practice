//Array - change element, length, access element by index
import java.util.*;
public class Arraycode {
	public static void main(String[] args) {
  int[] myNum = {1,2,3,4,5,6};
  String[] cars = {"Ford", "Volvo", "BMW", "Mazda"};
  System.out.println(cars[0]);
  cars[0] = "Opel";
  System.out.println(cars[0]);
  System.out.println(cars.length);
  
  for (int i=0; i<cars.length;i++) {                  //for loop
	  System.out.println(cars[i]);
  }
  for (String i : cars) {                      //for each loop
	  System.out.println(i);

  }
  for(int x : myNum) {
	  System.out.println(x);
  }
}

}