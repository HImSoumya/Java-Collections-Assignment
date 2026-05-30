
// WAP to remove even numbers from a Vector collection.
import java.util.Vector;

public class Main {

    public static void main(String[] args) {
        Vector<Integer> nums = new Vector<>();

        for (int i = 1; i <= 20; i++) {
            nums.add(i);
        }

        System.out.println("nums: " + nums);

        System.out.println("Let's remove even numbers from the Vector nums collection");
        for (int i = 0; i < nums.size(); i++) {
            if (nums.get(i) % 2 == 0) {
                nums.remove(i);
            }
        }

        System.out.println("Vector nums after removing even numbers: " + nums);
    }
}