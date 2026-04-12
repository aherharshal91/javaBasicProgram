package Collectionjavacode;
import java.util.ArrayList;
import java.util.Arrays;

public class ArrayToArrayList1 {
    public static void main(String[] args) {
        // Create an array of integers
        Integer[] array = {1, 2, 3, 4, 5};

        // Convert the array to an ArrayList
        ArrayList<Integer> arrayList = new ArrayList<>(Arrays.asList(array));

        // Display the original array and the ArrayList
        System.out.println("Original Array: " + Arrays.toString(array));
        System.out.println("Converted ArrayList: " + arrayList);
    }
}
