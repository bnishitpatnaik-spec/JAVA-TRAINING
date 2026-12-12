package DAY1;

import java.util.ArrayDeque;
import java.util.Deque;

public class QueueDemo2 {

	public static void main(String[] args) {
		Deque<Integer> d1 = new ArrayDeque<>();
		d1.offerLast(10);
		d1.offerLast(20);
		d1.offerLast(30);
		d1.offerFirst(5);
		System.out.println("d1: " + d1);

		Deque<Integer> d2 = new ArrayDeque<>();
		d2.offerLast(40);
		d2.offerLast(50);
		d2.offerLast(60);
		System.out.println("d2: " + d2);

		
		d2.addAll(d1);
		System.out.println("After addAll: " + d2);

		
		System.out.println("Peek first: " + d2.peekFirst());
		System.out.println("Peek last: " + d2.peekLast());
		System.out.println("Poll first: " + d2.pollFirst());
		System.out.println("Poll last: " + d2.pollLast());
		System.out.println("After polling both ends: " + d2);
	}

}