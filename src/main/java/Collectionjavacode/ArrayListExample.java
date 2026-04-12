package Collectionjavacode;
import java.util.ArrayList;
import java.util.Scanner;
// Java program raw logic  with collection framework write a program add a element at particular at arraylist
public class ArrayListExample {
    public static void main(String[] args) {
        // Create an ArrayList
        ArrayList<String> list = new ArrayList<>();

        // Add some initial elements to the ArrayList
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Date");

        // Display the initial ArrayList
        System.out.println("Initial ArrayList: " + list);

        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Get the index and element to be added from the user
        System.out.print("Enter the index where you want to add an element (0 to " + list.size() + "): ");
        int index = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character

        System.out.print("Enter the element you want to add: ");
        String element = scanner.nextLine();

        // Check if the index is valid
        if (index < 0 || index > list.size()) {
            System.out.println("Invalid index! Please enter a valid index.");
        } else {
            // Add the element at the specified index
            list.add(index, element);
            System.out.println("Updated ArrayList: " + list);
        }

        // Close the scanner
        scanner.close();
    }
}
