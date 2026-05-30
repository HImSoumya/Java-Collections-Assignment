
// WAP to add duplicate and null values in Vector and display all elements.
import java.util.Vector;

public class Main {

    public static void main(String[] args) {
        Vector<String> languages = new Vector<>();

        languages.add("Java");
        languages.add("Python");
        languages.add("JavaScript");
        languages.add("Java");
        languages.add(null);
        languages.add("C");
        languages.add("C++");

        System.out.println(languages);
    }
}