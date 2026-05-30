// WAP to store duplicate values in HashSet and observe output.

import java.util.HashSet;

public class Main {

    public static void main(String[] args) {
        HashSet<Object> languages = new HashSet<>();

        languages.add("Java");
        languages.add("JavaScript");
        languages.add("Python");
        languages.add("Java");
        languages.add("C++");

        System.out.println(languages);
    }
}