import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.util.*;
public class Reading {

	public static void main(String[] args) {
		try {
		File myObj = new File("performance.txt");
          if (myObj.createNewFile()) {
        	  System.out.println("File Created "+myObj.getName());
          }
          else {
        	  System.out.println("File already exist");
          }
		}
		catch (Exception e) {
			System.out.println("An error occured");
			e.printStackTrace();
		}
		try {
			FileWriter myObj1 = new FileWriter("performance.txt");
					myObj1.write("Files in java might be tricky, but it is fun enough");
			myObj1.close();
			System.out.println("Successfully wrote to the file");
		} catch (Exception e) {
			System.out.println("An error occured");
			e.printStackTrace();
		}
		try {
			FileReader myObj2 = new FileReader("performance.txt");
			Scanner myScanner = new Scanner(myObj2);
			while(myScanner.hasNextLine()) {
				System.out.println(myScanner.nextLine());
				
			}
			myScanner.close();
		} catch (FileNotFoundException e) {
			System.out.println("An error occured");
			e.printStackTrace();
		}
		File myObj4 = new File("performance.txt");
		if(myObj4.exists()) {
			System.out.println(myObj4.getName());
			System.out.println(myObj4.getAbsolutePath());
			System.out.println(myObj4.canRead());
			System.out.println(myObj4.canWrite());
			System.out.println(myObj4.length());
		}
		else {
			System.out.println("File does not exist");
		}
	}

}
