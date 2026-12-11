package DAY1;
import java.util.Arrays;

public class Sort1 {
	public static void main(String[] args) {
		int[] arr1= {50,20,30,40,10};
		int[] a=new int[10];
		Arrays.fill(a, 1, 6, 11);
		int idx=Arrays.binarySearch(arr1,10);
		System.out.println(idx);
		System.out.println(Arrays.toString(a));
	}

}
