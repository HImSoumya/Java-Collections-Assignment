
// ### 15) WAP to insert and remove elements from PriorityQueue.
import java.util.PriorityQueue;

public class Main {

    public static void main(String[] args) {
        PriorityQueue<Object> pq = new PriorityQueue<>();

        pq.add("Java");
        pq.add("JavaScript");
        pq.add("Python");
        pq.add("C++");
        pq.add("JavaScript");
        pq.add("PLSQL");

        System.out.println("Elements of PriorityQueue: " + pq);

        System.out.println("Head element (peek): " + pq.peek());

        System.out.println("Removed element (poll): " + pq.poll());
        System.out.println("PriorityQueue after first poll: " + pq);

        boolean isRemoved = pq.remove("JavaScript");
        System.out.println("Is JavaScript removed? " + isRemoved);
        System.out.println("Final PriorityQueue: " + pq);
    }
}