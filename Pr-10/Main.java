
// WAP to store integer values in TreeSet and display them in sorted order.
import java.util.TreeSet;

public class Main {

    public static void main(String[] args) {
        TreeSet<Integer> nums = new TreeSet<>();

        nums.add(50);
        nums.add(20);
        nums.add(40);
        nums.add(30);
        nums.add(10);

        System.out.println(nums);
    }
}