package logicalProgram;
// Java program raw logic write a program add a element at particular at arraylist
import java.util.ArrayList;

public class AddElementToArrayList {
    public static void main(String[] args) {
        // Create an ArrayList of Strings
        ArrayList<String> list = new ArrayList<>();

        // Add some elements to the ArrayList
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");

        // Print the original ArrayList
        System.out.println("Original ArrayList: " + list);

        // Specify the index where you want to add the new element
        int index = 1; // For example, add at index 1

        // Specify the new element to be added
        String newElement = "Orange";

        // Add the new element at the specified index
        list.add(index, newElement);

        // Print the updated ArrayList
        System.out.println("Updated ArrayList: " + list);
    }
}
