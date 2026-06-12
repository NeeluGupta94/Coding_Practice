class Car extends Vehicle{                                     //Inheritance
	public static void main(String[] args) {
	Car carObj = new Car();                                 //subclass object
	     System.out.println(brand("Audi or "));                          //static method - directly access
	     carObj.color("Red");                              //public method need class object to access
	     System.out.println(carObj.name);
	     carObj.setBrake("brake : Fail");               //Encapsulation : accessing private variable from superclass to subclass
	     System.out.println(carObj.getBrake());
	     String[] cars = {"Volvo", "BMW", "Audi", "Ford"};              //String array
	     int[] numbers = {10,20,30,40,50};                               //Int Array
	     System.out.println(cars[0]);
	     System.out.println(numbers[4]);
	     int i;
	     for(i=0;i<cars.length;i++) {                        //for loop for array
	    	 System.out.println(cars[i]);
	     }
	     for (int j : numbers) {                       //for each method for array
	    	  System.out.println(j);
	    	}
	     for (String k : cars) {                       //for each method for array
	    	  System.out.println(k);
	    	}
	}

}
