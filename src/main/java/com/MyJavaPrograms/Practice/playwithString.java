import java.util.Arrays;

public class playwithString {

	public static void main(String[] args) {
		String text = "complete the sentence";
		int count = text.split("\\s").length;
		String[] display = text.split("\\s");                  //String Array
		System.out.println(count);    
		System.out.println(display[1]);
		for (String k : display) {
			System.out.println(k);
		}

//Iteration of "for loop"		
        String myStr = "Hello";
        char[] arr = myStr.toCharArray();                     //character array
        System.out.println(arr);
        for (char i : arr){
        	 System.out.println(i);
        }
        
 // Reverse the string  
       System.out.println("Orignal String :"+ myStr);
       String reverseStr = "";
       for(int j=0; j < myStr.length(); j++) {
    	   reverseStr = myStr.charAt(j) + reverseStr;
    	   
       }
       System.out.println("Reverse String :" + reverseStr);
// Sort the Array       
       String[] cars = {"Volvo", "BMW", "Tesla", "Ford", "Fiat", "Mazda", "Audi"};
       Arrays.sort(cars);
       for (String a : cars) {
         System.out.println(a);
       }
	}
}
