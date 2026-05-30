
// WAP to insert elements at specific positions in LinkedList.
import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {
        LinkedList<Object> ls = new LinkedList<>();

        ls.add("Java");
        ls.add("JavaScript");
        ls.add("SQL");
        ls.add("C++");
        ls.add("PHP");

        System.out.println("Original LinkedList: " + ls);

        ls.add(1, "Python");

        System.out.println("After Inserting Element: " + ls);
    }
}