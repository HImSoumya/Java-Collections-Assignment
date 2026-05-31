
// ### 18) WAP to use ArrayDeque as Stack.
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Stack after pushing elements: " + stack);

        System.out.println("Top element (peek): " + stack.peek());

        System.out.println("Popped element: " + stack.pop());

        System.out.println("Stack after pop(): " + stack);

        System.out.println("Is stack empty? " + stack.isEmpty());
    }
}