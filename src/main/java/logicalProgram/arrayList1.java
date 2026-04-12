package logicalProgram;

import java.util.ArrayList;

//write a program add a element at particular at arraylist in java
public class arrayList1 {
    public static void main(String[] args) {
        // Create an ArrayList
        ArrayList<String> list = new ArrayList<>();

        // Add some elements to the ArrayList
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");

        // Print the original ArrayList
        System.out.println("Original ArrayList: " + list);

        // Add an element at a specific index
        int index = 1; // Specify the index where you want to add the element
        String element = "Orange"; // Specify the element to add
        list.add(index, element);

        // Print the updated ArrayList
        System.out.println("Updated ArrayList: " + list);
    }
}
