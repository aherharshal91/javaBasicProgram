package Collectionjavacode;
import java.util.ArrayList;
import java.util.Iterator;
// Java program raw logic  with collection framework write a program traverse or iterate arraylist using enhance for loop and iterator
public class IterateArrayList {
    public static void main(String[] args) {
        // Initializing the ArrayList with sample values
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Date");
        fruits.add("Elderberry");

        // Iterating using enhanced for loop
        System.out.println("Iterating using enhanced for loop:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // Iterating using Iterator
        System.out.println("\nIterating using Iterator:");
        Iterator<String> iterator = fruits.iterator();
        while (iterator.hasNext()) {
            String fruit = iterator.next();
            System.out.println(fruit);
        }
    }
}
