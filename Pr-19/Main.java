// ### 19) WAP to use ArrayDeque as Queue.
import java.util.ArrayDeque;
import java.util.Queue;

public class Main {

    public static void main(String[] args) {
         Queue<String> line = new ArrayDeque<>();
 
        line.add("Java");
        line.add("Python");
        line.add("JavaScript");
        System.out.println("Queue after additions: " + line);
 
        String frontElement = line.peek();
        System.out.println("Element at the front: " + frontElement);
 
        String removedElement = line.poll();
        System.out.println("Removed element: " + removedElement);
        System.out.println("Queue after removal: " + line);
 
        System.out.println("Current queue size: " + line.size());
        System.out.println("Is the queue empty? " + line.isEmpty());
    }
}
