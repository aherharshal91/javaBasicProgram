package Collectionjavacode;
import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListTraversal {
    public static void main(String[] args) {
        // Initializing the ArrayList with some sample data
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Date");
        fruits.add("Elderberry");

        // Traversing using enhanced for loop
        System.out.println("Traversing using enhanced for loop:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // Traversing using Iterator
        System.out.println("\nTraversing using Iterator:");
        Iterator<String> iterator = fruits.iterator();
        while (iterator.hasNext()) {
            String fruit = iterator.next();
            System.out.println(fruit);
        }
    }
}

// ArrayList Initialization:
//
//An ArrayList named fruits is created and initialized with several fruit names.
//Enhanced For Loop:
//
//The enhanced for loop is used to iterate over the ArrayList.
//This loop simplifies the syntax and automatically manages the iteration.
//Each fruit in the list is printed to the console.
//Using Iterator:
//
//An Iterator is created for the ArrayList.
//The while loop checks if there is a next element using hasNext() and retrieves the next element with next().
//Each fruit is printed to the console within this loop.
//Output of the Program:
//When you run the program, you will see the following output:
//
//Copy code
//
//Traversing using enhanced for loop:
//Apple
//Banana
//Cherry
//Date
//Elderberry
//
//Traversing using Iterator:
//Apple
//Banana
//Cherry
//Date
//Elderberry
//This output shows that both methods successfully traverse the ArrayList, displaying all the elements.
// The enhanced for loop provides a more concise and readable way to iterate through the collection,
// while the Iterator provides more control, especially useful if you need to modify the collection during iteration.