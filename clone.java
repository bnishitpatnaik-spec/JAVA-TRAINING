package DAY1;

import java.util.Arrays;

public class clone {
	public static void main(String[] args) {
		int[] a= {10,20,30,0,1};
		int[] d= {0,0,0,0,0,0};
		int[] b=Arrays.copyOf(a, 5);
		int[] c=Arrays.copyOfRange(a, 0, 2);
		System.arraycopy(a, 1, d, 0, 2);
		System.out.println(Arrays.toString(b));
		System.out.println(Arrays.toString(c));
		System.out.println(Arrays.toString(d));
		System.out.println(Arrays.equals(a, b));
		System.out.println(Arrays.compare(a, b));
		System.out.println(Arrays.mismatch(a, d));
	}

}
