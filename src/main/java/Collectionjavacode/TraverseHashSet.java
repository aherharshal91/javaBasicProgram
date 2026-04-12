package Collectionjavacode;
import java.util.HashSet;
import java.util.Iterator;
// Java program raw logic  with collection framework write a program to traverse or iterate hashset
public class TraverseHashSet {
    public static void main(String[] args) {
        // Create a HashSet to hold string elements
        HashSet<String> hashSet = new HashSet<>();

        // Adding some elements to the HashSet
        hashSet.add("Apple");
        hashSet.add("Banana");
        hashSet.add("Cherry");
        hashSet.add("Date");
        hashSet.add("Elderberry");

        // Method 1: Using an enhanced for loop
        System.out.println("Traversing using enhanced for loop:");
        for (String fruit : hashSet) {
            System.out.println(fruit);
        }

        // Method 2: Using an Iterator
        System.out.println("\nTraversing using Iterator:");
        Iterator<String> iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            String fruit = iterator.next();
            System.out.println(fruit);
        }

        // Method 3: Using Java 8 forEach with lambda expression
        System.out.println("\nTraversing using Java 8 forEach:");
        hashSet.forEach(fruit -> System.out.println(fruit));
    }

}
