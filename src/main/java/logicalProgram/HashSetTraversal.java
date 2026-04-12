package logicalProgram;

import java.util.HashSet;
import java.util.Iterator;

// Java program raw logic write a program to traverse or iterate hashset
public class HashSetTraversal {

    public static void main(String[] args) {
        // Create a HashSet
        HashSet<String> set = new HashSet<>();
        set.add("Apple");
        set.add("Banana");
        set.add("Cherry");

        // Method 1: Using an Iterator
        System.out.println("Using Iterator:");
        Iterator<String> iterator = set.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // Method 2: Using enhanced for loop
        System.out.println("\nUsing enhanced for loop:");
        for (String element : set) {
            System.out.println(element);
        }

        // Method 3: Using forEach method with lambda expression
        System.out.println("\nUsing forEach method:");
        set.forEach(element -> System.out.println(element));
    }
}
