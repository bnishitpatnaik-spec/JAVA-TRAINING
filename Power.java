package DAY1;

public class Power {

	public static void main(String[] args) {
		int[] arr= {5,3,8,6,9};
		for(int i=0; i<=arr.length-1; i++) {
			arr[i]=arr[i]*arr[i];
			}
		for(int i=0; i<=arr.length-1; i++) {
			System.out.print(arr[i]+" ");
			}
		
	}
}
