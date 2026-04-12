package Collectionjavacode;
import java.util.ArrayList;
import java.util.Scanner;
//  Java program raw logic  with collection framework write a program add a element at particular at arraylist
public class AddElementToArrayList {

    public static void main(String[] args) {
        // Create an ArrayList to hold string elements
        ArrayList<String> list = new ArrayList<>();

        // Adding some initial elements to the ArrayList
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");

        // Display the current elements in the ArrayList
        System.out.println("Current ArrayList: " + list);

        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Ask user for the element to add
        System.out.print("Enter the element to add: ");
        String elementToAdd = scanner.nextLine();

        // Ask user for the position to add the element
        System.out.print("Enter the index (0 to " + list.size() + ") to add the element: ");
        int index = scanner.nextInt();

        // Check if the index is valid
        if (index >= 0 && index <= list.size()) {
            // Add the element at the specified index
            list.add(index, elementToAdd);
            System.out.println("Updated ArrayList: " + list);
        } else {
            System.out.println("Invalid index! Please enter a valid index.");
        }

        // Close the scanner
        scanner.close();
    }
}
