//Remove Duplicates from array
import java.util.*;
public class Re_Dup_Arr {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 2, 4, 1};
		int[] arr1 = Arrays.stream(arr).distinct().toArray();
		System.out.println(Arrays.toString(arr1));
		

Set<Integer> set = new LinkedHashSet<>();            // all Set Impliments allows only unique elements and LinkedhashSet maintain insertion order
for (int num : arr) {
    set.add(num);
}

System.out.println(set); // [1, 2, 3, 4, 5]


	}

}
