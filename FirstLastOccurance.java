package DAY1;

import java.util.Arrays;
import java.util.Scanner;

public class FirstLastOccurance {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int size=0;
		System.out.println("Enter Size of Array:");
		size=sc.nextInt();
		int[] arr=new int[size];
		for(int i=0; i< size; i++)
		{
			System.out.println("Enter element"+" "+ i);
			arr[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(arr));
		
		int target=3;
		int count=0;
		for(int num: arr)
		{
			if(num==target)
			{
				count+=1;
			}
		
			
		}
		System.out.println(count);
		sc.close();
	}

	

}
