package DAY1;

import java.util.Arrays;

public class Calculations {

	public static void main(String[] args) {
		int[] a= {10,20,30,40,50};
		int sum=Arrays.stream(a).sum();
		int min=Arrays.stream(a).min().orElse(0);
		double avg=Arrays.stream(a).average().orElse(0);
		int[] even=Arrays.stream(a).filter(x->x%2==0).toArray();
		long even2=Arrays.stream(a).filter(x->x%2!=0).count();
		System.out.println(sum);
		
		System.out.println(min);
		System.out.println(avg);
		System.out.println(Arrays.toString(even));
		System.out.println(even2);
	}
	

}
