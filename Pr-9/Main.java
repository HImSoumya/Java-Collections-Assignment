
// WAP to store elements in LinkedHashSet and maintain insertion order.
import java.util.LinkedHashSet;

public class Main {

    public static void main(String[] args) {
        LinkedHashSet<Object> lhs = new LinkedHashSet<>();

        lhs.add("Java");
        lhs.add("Python");
        lhs.add("JavaScript");
        lhs.add("C+++");
        lhs.add("PHP");

        System.out.println(lhs);
    }
}