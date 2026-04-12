package Collectionjavacode;
import java.util.HashSet;
import java.util.Iterator;

public class TraverseHashSet1 {
    public static void main(String[] args) {
        // Create a HashSet to hold string elements
        HashSet<String> hashSet = new HashSet<>();

        // Adding elements to the HashSet
        hashSet.add("Apple");
        hashSet.add("Banana");
        hashSet.add("Cherry");
        hashSet.add("Date");
        hashSet.add("Elderberry");

        // Display the HashSet
        System.out.println("HashSet: " + hashSet);

        // Method 1: Using Iterator
        System.out.println("\nIterating using Iterator:");
        Iterator<String> iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // Method 2: Using for-each loop
        System.out.println("\nIterating using for-each loop:");
        for (String fruit : hashSet) {
            System.out.println(fruit);
        }

        // Method 3: Using Java 8 Stream API
        System.out.println("\nIterating using Stream API:");
        hashSet.stream().forEach(System.out::println);
    }
}
