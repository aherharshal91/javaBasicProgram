package logicalProgram;

import java.util.ArrayList;
//  write a program add a element at particular at arraylist


public class AddElementUInArrayList {

    public static void main(String[] args) {
        // Create an ArrayList
        ArrayList<String> list = new ArrayList<>();

        // Add some elements to the ArrayList
        list.add("Element 1");
        list.add("Element 2");
        list.add("Element 4");

        // Print the original ArrayList
        System.out.println("Original ArrayList: " + list);

        // Add an element at a specific index
        int index = 2; // Index where you want to add the new element
        String newElement = "Element 3";
        list.add(index, newElement);

        // Print the updated ArrayList
        System.out.println("Updated ArrayList: " + list);
    }
}
