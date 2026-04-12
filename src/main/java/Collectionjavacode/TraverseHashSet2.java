package Collectionjavacode;
import java.util.HashSet;
import java.util.Iterator;

public class TraverseHashSet2 {
    public static void main(String[] args) {
        // Create a HashSet to hold string elements
        HashSet<String> hashSet = new HashSet<>();

        // Adding elements to the HashSet
        hashSet.add("Apple");
        hashSet.add("Banana");
        hashSet.add("Cherry");
        hashSet.add("Date");
        hashSet.add("Elderberry");

        // Method 1: Using an Iterator
        System.out.println("Using Iterator:");
        Iterator<String> iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // Method 2: Using enhanced for-loop (for-each)
        System.out.println("\nUsing Enhanced For-Loop:");
        for (String fruit : hashSet) {
            System.out.println(fruit);
        }

        // Method 3: Using forEach method with lambda expression (Java 8 and above)
        System.out.println("\nUsing forEach with Lambda Expression:");
        hashSet.forEach(fruit -> System.out.println(fruit));
    }
}
