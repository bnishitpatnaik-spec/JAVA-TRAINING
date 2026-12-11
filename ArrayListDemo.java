package DAY1;
import java.util.*;

public class ArrayListDemo {

	public static void main(String[] args) {
		ArrayList<Integer> a= new ArrayList<>();
		ArrayList<Integer> b= new ArrayList<>();;
		b.add(10);
		b.add(20);
		a.add(10);
		a.add(0,400);
		a.add(500);
		System.out.println(a);
		System.out.println(a.get(0));
		System.out.println(a.set(1,500));
		System.out.println(a);
		System.out.println(a.get(0));
		System.out.println(a.contains(500));
		System.out.println(a);
		System.out.println(a.lastIndexOf(500));
		System.out.println(a.addAll(b));
		System.out.println(a);
		System.out.println(a.retainAll(b));
		System.out.println(a);
		System.out.println(a.retainAll(Arrays.asList(10)));
		System.out.println(a);
		
		
		

	}

}
