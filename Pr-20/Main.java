// ### 20) WAP to compare Stack and ArrayDeque for stack operations.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;


public class Main {

    public static void main(String[] args) {
        System.out.println("=== Legacy Stack ===");
        Stack<String> modernStack = new Stack<>();
         
        modernStack.push("Java");
        modernStack.push("Python");
        modernStack.push("JavaScript");
        System.out.println("Stack after pushes: " + modernStack);
         
        System.out.println("Top element (Peek): " + modernStack.peek());
         
        System.out.println("Removed: " + modernStack.pop());
        System.out.println("Removed: " + modernStack.pop());
        System.out.println("Stack remaining: " + modernStack);
        System.out.println();

 
        System.out.println("=== Modern ArrayDeque ===");
        Deque<String> dequeStack = new ArrayDeque<>();
         
        dequeStack.push("Java");
        dequeStack.push("Python");
        dequeStack.push("JavaScript");
        System.out.println("ArrayDeque after pushes: " + dequeStack);
         
        System.out.println("Top element (Peek): " + dequeStack.peek());
         
        System.out.println("Removed: " + dequeStack.pop());
        System.out.println("Removed: " + dequeStack.pop());
        System.out.println("ArrayDeque remaining: " + dequeStack);
    }
}