
// WAP to compare HashSet and LinkedHashSet outputs.
import java.util.HashSet;
import java.util.LinkedHashSet;

public class Main {

    public static void main(String[] args) {
        HashSet<Object> hs = new HashSet<>();

        hs.add("Java");
        hs.add("JavaScript");
        hs.add("Python");
        hs.add("C++");
        hs.add("SQL");

        System.out.println("HashSet Elements : " + hs);

        LinkedHashSet<Object> lhs = new LinkedHashSet<>();
        lhs.add("Java");
        lhs.add("JavaScript");
        lhs.add("Python");
        lhs.add("C++");
        lhs.add("SQL");

        System.out.println("LinkedHashSet Elements : " + lhs);
    }
}