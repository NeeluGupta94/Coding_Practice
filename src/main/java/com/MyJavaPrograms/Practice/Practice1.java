import java.util.*;
import java.util.ArrayList;
public class Practice1{
static void myName(String myName, int myAge){
System.out.println(myName + " is " + myAge);
}
//Static method
static void myStatic(){
System.out.println("This is a static method");
}
//Public method
public void myPublic(int x, int y){
System.out.println(x+y);
}
public static void main(String[] args){
System.out.println("Hello World");
myName("Neelu",32);
//ArrayList
List<String> cars = new ArrayList<>();
cars.add("Volvo");
cars.add("BMW");
cars.add("Audi");
cars.add("Ford");
Iterator<String> it = cars.iterator();
while(it.hasNext()){                                              //Iterator is used for Loop through collections
	System.out.println("Iterator Output :" + it.next());
}

//for loop
for(int i=0; i<cars.size();i++){
System.out.println("for loop output " + cars.get(i));
}
for(String val:cars) {
	System.out.println("ForEach loop Output " + val);
}
cars.set(0,"Boleno");
Collections.sort(cars);
System.out.println(cars);
System.out.println(cars.size());
System.out.println(cars.remove(2));
cars.clear();
System.out.println(cars);
myStatic();
Practice1 myObj = new Practice1();              //class obj
myObj.myPublic(5,8);                        //access public method using obj
Scanner myScanner = new Scanner(System.in);
System.out.println("Enter Username");
String Username = myScanner.nextLine(); 
System.out.println("Username is " + Username);
int[] arr1 = {1,2,3,4,5};
String sen = "My name is Neelu";
String[] arr2 = sen.split(" ");
System.out.println(Arrays.toString(arr2));           //print array
for(int var1 : arr1) {
	System.out.println(var1);
}
for(String var2 : arr2) {
	System.out.println(var2);

	String word = "banana";
	System.out.println(word.charAt(0));
	char[] word_arr = word.toCharArray();
	System.out.println(word_arr);
	String str = new String(word_arr);
    System.out.println(str);
}
}
}
