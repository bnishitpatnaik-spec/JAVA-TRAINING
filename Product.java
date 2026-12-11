package DAY1;

public class Product {

	public static void main(String[] args) {
		int[] arr1= {5,3,8,6,9};
		int[] arr2= {5,3,8,6,9};
		int[] arr3= new int[5];
		
		for(int i=0; i<=arr1.length-1; i++) {
			arr3[i]=arr1[i]*arr2[i];
			}
		for(int i=0; i<=arr3.length-1; i++) {
			System.out.print(arr3[i]+" ");
			}
		
	}
}
