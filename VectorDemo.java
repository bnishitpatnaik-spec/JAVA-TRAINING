package DAY1;
import java.util.*;

public class VectorDemo {
	public static void main(String[] args) {
		Vector<Integer> a= new Vector<>();
		Vector<Integer> b=new Vector<>();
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
		System.out.println(a.contains(50));
		System.out.println(a.isEmpty());
		a.clear();
		System.out.println(a);
		
		a.addAll(b);
		System.out.println(a);
		a.sort(null);
		System.out.println(a);
		a.retainAll(b);
		System.out.println(a);
		System.out.println(a.capacity());
			
			
			

		}

	}

