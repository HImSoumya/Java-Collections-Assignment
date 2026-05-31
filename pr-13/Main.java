
// ### 13) WAP to remove duplicate elements from an ArrayList using HashSet.
import java.util.ArrayList;
import java.util.HashSet;

public class Main {

    public static void main(String[] args) {
        ArrayList<Object> al = new ArrayList<>();
        al.add("Java");
        al.add("JavaScript");
        al.add("Python");
        al.add("Java");
        al.add("JavaScript");
        al.add("SQL");
        al.add("C++");

        System.out.println("Elements of ArrayList: " + al);

        HashSet<Object> hs = new HashSet<>(al);
        System.out.println("Elements of HashSet: " + hs);
    }
}