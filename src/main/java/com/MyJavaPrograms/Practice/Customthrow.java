public class Customthrow {
 static void checkAge(int age) {
	 if(age<18) {
		 throw new ArithmeticException("Access Denied-you must be atleast 18 years old.");
	 }else {
		 System.out.println("Access Granted - you are old enough !");
	 }
 }
 
public static void main(String[] args) {
	checkAge(15);
	}
}
