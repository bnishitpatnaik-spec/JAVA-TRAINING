package DAY1;

import java.util.Scanner;
import java.util.Arrays;

public class StringPal {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String a=sc.next();
		String b=null;
		char[] c=a.toCharArray();
		int left=0;
		int right=c.length -1;
		char temp=0;
		while(left<=right)
		{
			temp=c[left];
			c[left]= c[right];
			c[right]=temp;
			left++;
			right--;
		}
		b= new String(c);
		System.out.println(a.equals(b));
		
		

	}

}
