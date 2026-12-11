package DAY1;
import java.util.*;

public class LinkedListDemo {

	public static void main(String[] args) {
		LinkedList<Integer> a= new LinkedList<>();
		LinkedList<Integer> b=new LinkedList<>();
	    a.add(20);
		a.add(30);
		b.add(20);
		b.add(30);
		a.add(2,40);
		a.set(2,50);
		a.add(20);
		System.out.println(a);
		System.out.println(a.get(1));
		System.out.println(a.lastIndexOf(20));
		System.out.println(a.getFirst());
		System.out.println(a.getLast());
		System.out.println(a.removeFirst());
		a.addAll(b);
		System.out.println(a);
		
		
		

	}

}
