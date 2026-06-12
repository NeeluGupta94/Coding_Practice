import java.util.*;
public class Employee {
	
      public String name = "Neelu";
      protected int id = 102;
      private int salary = 40000;
      public void displayDetails() {
    	  System.out.println("Name : " +name + ", Id : "+id + ", Salary : " + salary);
      }
     class Manager extends Employee{
    	 public String name = "Shubham";
         protected int id = 101;
         private int salary = 60000;
    	 int overtimeHours = 2;
    	 public int calculateTotolSalary() {
    		 return salary + (overtimeHours*200);
    	 }
    	 
     }
	public static void main(String[] args) {
		
		Employee myObj = new Employee();
		myObj.displayDetails();

	}

}
