//String is an object
import java.util.Scanner;                                   //User Input
public class Vehicle {
    public String name = "Vehicles are car, bike, scooty, truck....";        //Class attribute or variables
    private String brake = "Pass";                    //Encapsulation
    public String getBrake() {                        //getter
    	return brake;
    }
    public void setBrake(String newBrake) {                 //Setter
    	this.brake = newBrake;
    }
   static String brand(String other) {                   // Pass the return type parameter to static method
	   return other + "Baleno";
   } 
   public void color(String choice) {                         //Pass the parameter into the public method
	   System.out.println("Color : Blue " + "or " + choice );
   }
	public static void main(String[] args) {
		Vehicle vehicleObj = new Vehicle();                 //Class Object
		 System.out.println(vehicleObj.name);                     //Access class attribute
		System.out.println("I like car...");                        //simple print statement
     System.out.println(brand("Brand : Toyota or "));                    //Access static method (no need class obj)
     vehicleObj.color("Red");                                            //Access public method using class obj
     System.out.println("Brake is " + vehicleObj.brake);                   //Access private attribute
     
     Scanner scannerObj = new Scanner(System.in);                  //use of Scanner for userinput
     System.out.println("Enter Username :");
     String userName = scannerObj.nextLine();                        //next can not read two words separated by space and next() places the cursor in the same line after reading the input
     String userProfile = scannerObj.nextLine();
     int userAge = scannerObj.nextInt();
     System.out.println("UserName is " + userName);
     System.out.println("UserProfile is " + userProfile);
     System.out.println("UserAge is " + userAge);
		Apple myObj = new Apple();                                      //subclass(Apple)'s object of interface class(Fruit) 
		myObj.peeling();                                                  //interface method
		myObj.cutting();
     
		Duck duckObj = new Duck();                                     //abstract subclass object
		duckObj.sound();                                                  //access abstract method
		duckObj.sleep();
	}
}
