package Collectionjavacode;
import java.util.ArrayList;
import java.util.Arrays;

public class ArrayToArrayList {
    public static void main(String[] args) {
        // Create an array of strings
        String[] fruitsArray = {"Apple", "Banana", "Cherry", "Date", "Elderberry"};

        // Convert the array to an ArrayList
        ArrayList<String> fruitsList = new ArrayList<>(Arrays.asList(fruitsArray));

        // Display the contents of the ArrayList
        System.out.println("ArrayList created from array: " + fruitsList);

        // You can also demonstrate adding more elements to the ArrayList
        fruitsList.add("Fig");
        fruitsList.add("Grapes");

        // Display the updated ArrayList
        System.out.println("Updated ArrayList: " + fruitsList);
    }

}

// Imports: We import ArrayList and Arrays to work with collections and arrays.
//Creating an Array: We define an array of strings called fruitsArray.
//Converting Array to ArrayList: We convert the array to an ArrayList using Arrays.asList(), which provides a fixed-size list backed by the specified array. We then use this to initialize a new ArrayList.
//Displaying the ArrayList: We print out the contents of the ArrayList.
//Updating the ArrayList: We demonstrate adding more elements to the ArrayList and print the updated list.
//How to Run:
//Copy the code into a Java file named ArrayToArrayList.java.
//Compile the program using javac ArrayToArrayList.java.
//Run the program using java ArrayToArrayList.
//This program effectively shows how to convert an array into an ArrayList and how to manipulate the ArrayList after the conversion.