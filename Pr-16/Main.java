
// ### 16) WAP to demonstrate natural sorting in PriorityQueue.
import java.util.PriorityQueue;

public class Main {

    public static void main(String[] args) {
        PriorityQueue<Object> pq = new PriorityQueue<>();

        pq.add("E");
        pq.add("B");
        pq.add("A");
        pq.add("D");
        pq.add("C");

        System.out.println("Elements of PriorityQueue: " + pq);
    }
}