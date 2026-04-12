package Collectionjavacode;
import java.util.ArrayList;
import java.util.Iterator;
// Java program raw logic  with collection framework
// write a program remove all zero from arraylist input - {0,22,35,89,0,16,64,0,82,0,12,0}

public class RemoveZerosFromArrayList {

    public static void main(String[] args) {
        // Initialize the ArrayList with the given values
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

        // Print the original ArrayList
        System.out.println("Original ArrayList: " + numbers);

        // Remove all zeros from the ArrayList using an Iterator
        Iterator<Integer> iterator = numbers.iterator();
        while (iterator.hasNext()) {
            if (iterator.next() == 0) {
                iterator.remove();
            }
        }

        // Print the modified ArrayList
        System.out.println("ArrayList after removing zeros: " + numbers);
    }
}

//ArrayList Initialization: An ArrayList<Integer> named numbers is created and initialized with the provided values.
//Original ArrayList: The original contents of the ArrayList are printed.
//Iterator Usage: An Iterator is used to traverse through the list. If the current element is 0, it is removed using iterator.remove().
//Final Output: The modified ArrayList, which no longer contains any zeros, is printed.
//Output:
//When you run the program, the output will be:
//
//Copy code
//
//Original ArrayList: [0, 22, 35, 89, 0, 16, 64, 0, 82, 0, 12, 0]
//ArrayList after removing zeros: [22, 35, 89, 16, 64, 82, 12]
//This program effectively removes all occurrences of 0 from the original ArrayList.