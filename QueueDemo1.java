package DAY1;

import java.util.ArrayDeque;
import java.util.Queue;

public class QueueDemo1 {

	public static void main(String[] args) {
		Queue<Integer> q1 = new ArrayDeque<>();
		q1.offer(10);
		q1.offer(20);
		q1.offer(30);
		q1.offer(40);
		q1.offer(50);
		System.out.println("q1: " + q1);

		Queue<Integer> q2 = new ArrayDeque<>();
		q2.offer(60);
		q2.offer(70);
		q2.offer(80);
		q2.offer(90);
		q2.offer(100);
		System.out.println("q2: " + q2);

		
		q2.addAll(q1);
		System.out.println("After addAll: " + q2);

		
		System.out.println("Peek front: " + q2.peek());

		
		System.out.println("Poll front: " + q2.poll());
		System.out.println("After poll: " + q2);
	}

}