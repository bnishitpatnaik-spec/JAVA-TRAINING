package DAY1;

import java.util.Arrays;

public class nestedarrays {

	public static void main(String[] args) {
		int[][] arr= {{0,1},{1,2}};
		int[][] arr2= {{0,1},{1,2}};
		System.out.println(Arrays.deepToString(arr));
		System.out.println(Arrays.deepEquals(arr,arr2));
	}

}
