// WAP to display TreeSet elements in descending order.
import java.util.TreeSet;
import java.util.Collections; 
public class Main {

    public static void main(String[] args) {
        TreeSet<Object> ts = new TreeSet<>(Collections.reverseOrder());

        ts.add("B");
        ts.add("E");
        ts.add("C");
        ts.add("J");
        ts.add("D");
        ts.add("A");
        ts.add("F");
        ts.add("H");
        ts.add("G");
        ts.add("I");

        System.out.println("Elements of TreeSet: "+ts);
    }
}