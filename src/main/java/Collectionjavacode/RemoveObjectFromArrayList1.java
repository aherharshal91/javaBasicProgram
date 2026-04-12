package Collectionjavacode;
import java.util.ArrayList;
import java.util.Scanner;
public class RemoveObjectFromArrayList1 {
    public static void main(String[] args) {
        // Create an ArrayList to hold Integer elements
        ArrayList<Integer> list = new ArrayList<>();

        // Adding some initial elements to the ArrayList
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        // Display the current elements in the ArrayList
        System.out.println("Current ArrayList: " + list);

        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Ask user for the element to remove
        System.out.print("Enter the Integer to remove: ");
        Integer elementToRemove = scanner.nextInt();

        // Attempt to remove the element from the ArrayList
        boolean isRemoved = list.remove(elementToRemove);

        // Check if the element was removed and display the result
        if (isRemoved) {
            System.out.println("Element " + elementToRemove + " removed successfully.");
        } else {
            System.out.println("Element " + elementToRemove + " not found in the ArrayList.");
        }

        // Display the updated ArrayList
        System.out.println("Updated ArrayList: " + list);

        // Close the scanner
        scanner.close();
    }
}
