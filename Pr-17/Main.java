
// WAP to perform addFirst() and addLast() operations using ArrayDeque.
import java.util.ArrayDeque;

public class Main {

    public static void main(String[] args) {
        ArrayDeque<Object> ad = new ArrayDeque<>();

        ad.add("Java");
        ad.add("JavaScript");
        ad.add("SQL");
        ad.add("Python");
        ad.add("PLSQL");

        System.out.println("Original Elements of ArrayDequeue: " + ad);

        ad.addFirst("C++");
        ad.addLast("Ruby");

        System.out.println("Elements of ArrayDequeue after addFirst & addLast: " + ad);
    }
}