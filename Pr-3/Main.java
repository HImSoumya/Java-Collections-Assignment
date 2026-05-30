
// WAP to perform push(), pop(), and peek() operations using Stack.
import java.util.Stack;

public class Main {

    public static void main(String[] args) {
        Stack<Object> st = new Stack<>();

        st.push("Java");
        st.push("Python");
        st.push(114);
        st.push("C++");
        st.push("JavaScript");

        System.out.println("st contents: " + st);

        System.out.println("pop() operation on st: " + st.pop());
        System.out.println("peek() operation on st: " + st.peek());
    }
}