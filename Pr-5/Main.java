
// WAP to search an element in ArrayList using contains() method.
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        ArrayList<Object> al = new ArrayList<>();

        al.add("Java");
        al.add("JavaScript");
        al.add("Python");
        al.add("Ruby");
        al.add("PHP");

        System.out.println("ArrayList: " + al);
        System.out.println("Searching for JavaScript in the ArrayList: " + al.contains("JavaScript"));
    }
}