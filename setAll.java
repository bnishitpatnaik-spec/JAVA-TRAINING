package DAY1;

import java.util.Arrays;

public class setAll {
	public static void main(String[] args)
	{
		int[] a = new int[10];
		Arrays.setAll(a,  i->(i+1)*10);
		System.out.println(Arrays.toString(a));
	}

}
