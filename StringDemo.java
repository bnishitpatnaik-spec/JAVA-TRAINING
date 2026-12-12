package DAY1;

import java.util.Arrays;

public class StringDemo {
	public static void main(String[] args)
	{
		String s1= new String("Java");
		StringBuffer s2= new StringBuffer("Java");
		StringBuilder s3= new StringBuilder("Java");
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		String a="Java";
		String b=a;
		System.out.println(a);
		System.out.println(b);
		a=a.concat(" Lab");
		System.out.println(a);
		System.out.println(b);
		String s4=String.join("-","red","green","yellow");
		System.out.println(s4);
		String s5=String.join("-",s1,s2,s3,s4);
		System.out.println(s5);
		int number=123;
		String s6=String.valueOf(number);
		System.out.println(s6);
		System.out.println(" ".isEmpty());
		System.out.println(" ".isBlank());
		String[] res=s4.split("-");
		System.out.println(Arrays.toString(res));
		String s="112a33b";
		System.out.println(s.replaceAll("[0-9]", " "));
		String s7=" Java ";
		System.out.println(s7.strip());
		
;
		
		
		
		
	}

}
