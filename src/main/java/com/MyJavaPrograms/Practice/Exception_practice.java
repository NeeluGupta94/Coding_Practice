import java.util.*;
public class Exception_practice {

	public static void main(String[] args) {
		try {
			int[] myNumbers = {10,20,30};
			System.out.println(myNumbers[10]);
		} catch (Exception e) {
			System.out.println("Something went wrong");
		}finally {
			System.out.println("try-catch is finished");
		}

	}

}
