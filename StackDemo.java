package DAY1;
import java.util.*;

public class StackDemo{

	public static void main(String[] args) {
		Stack<Integer> a= new Stack<>();
	    a.push(20);
		a.push(30);;
		System.out.println(a);
		System.out.println(a.get(1));
		System.out.println(a.lastIndexOf(20));
		System.out.println(a.peek());
		System.out.println(a.isEmpty());
		System.out.println(a.pop());
		System.out.println(a.size());
		System.out.println(a.contains(10));
		
		System.out.println(a.empty());
		System.out.println(a);
		a.clear();
		System.out.println(a);
		
		
		

	}

}
