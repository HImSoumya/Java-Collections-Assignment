
// 1) WAP to store 10 integer values in an ArrayList and display them using for-each loop.
import java.util.ArrayList;

class Main {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(101);
        nums.add(102);
        nums.add(103);
        nums.add(104);
        nums.add(105);
        nums.add(106);
        nums.add(107);
        nums.add(108);
        nums.add(109);
        nums.add(110);

        for (Integer num : nums) {
            System.out.println(num);
        }
    }
}