public class LongStrFind {

	public static void main(String[] args) {
	String str = "I am learning stream in Java";
	String[] arr = str.split(" ");
	int len_str = str.split(" ").length;
	String longest = arr[0];
	for(int i =1;i<len_str; i++) {
		if(arr[i].length()>longest.length()) {
		longest = arr[i];
		}
	}
	System.out.println("Longest word :" +longest);           //print the statement after for loop
	}

}
