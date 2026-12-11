package DAY1;

import java.util.Arrays;

public class ShallowCopy {

	public static void main(String[] args) {
		int[][] a= {{10,20},{30,40}};
		int[][] b=a.clone();
		a[0][0]=100;
		System.out.println(Arrays.deepToString(a));
		System.out.println(Arrays.deepToString(b));
		


	}

}
