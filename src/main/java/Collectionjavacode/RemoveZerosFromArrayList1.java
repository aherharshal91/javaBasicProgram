package Collectionjavacode;
import java.util.ArrayList;
import java.util.Iterator;

public class RemoveZerosFromArrayList1 {
    public static void main(String[] args) {
        // Initializing the ArrayList with given values
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(0);
        numbers.add(22);
        numbers.add(35);
        numbers.add(89);
        numbers.add(0);
        numbers.add(16);
        numbers.add(64);
        numbers.add(0);
        numbers.add(82);
        numbers.add(0);
        numbers.add(12);
        numbers.add(0);

        System.out.println("Original List: " + numbers);

        // Remove all zeros from the ArrayList
        Iterator<Integer> iterator = numbers.iterator();
        while (iterator.hasNext()) {
            Integer number = iterator.next();
            if (number == 0) {
                iterator.remove();
            }
        }

        // Display the updated ArrayList
        System.out.println("Updated List (Zeros removed): " + numbers);
    }
}
