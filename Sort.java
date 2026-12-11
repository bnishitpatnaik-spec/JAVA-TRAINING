package DAY1;
import java.util.Arrays;

public class Sort {
	public static void main(String[] args) {
		int[] arr1= {50,20,30,40,10};
		int n=arr1.length;
		Arrays.sort(arr1,1,n);
		System.out.println(Arrays.toString(arr1));
	}

}
