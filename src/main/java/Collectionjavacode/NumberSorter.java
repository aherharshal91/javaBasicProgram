package Collectionjavacode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// java program raw logic  with collection framework
// write a program that sort number array using comparable and comparator interface
public class NumberSorter {
    public static void main(String[] args) {
        // Creating a list of numbers
        List<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(2);
        numbers.add(8);
        numbers.add(1);
        numbers.add(9);


        // Using Comparable interface to sort numbers in ascending order
        Collections.sort(numbers);
        System.out.println("Ascending order: " + numbers);


        // Using Comparator interface to sort numbers in descending order
        Comparator<Integer> descendingComparator = Collections.reverseOrder();
        Collections.sort(numbers, descendingComparator);
        System.out.println("Descending order: " + numbers);
    }

}

// In this program, we create a list of numbers using the ArrayList class. We add some numbers to the list.
//To sort the numbers in ascending order, we use the Collections.sort() method.
// This method internally uses the Comparable interface, which is implemented by the Integer class.
// The Comparable interface provides a natural ordering for objects of a class.
// Since Integer implements Comparable, we can directly use the Collections.sort() method to sort the numbers in ascending order.
//To sort the numbers in descending order, we use the Comparator interface.
// We create a Comparator object using the Collections.reverseOrder() method,
// which returns a comparator that imposes the reverse of the natural ordering.
// We then pass this Comparator object as the second argument to the Collections.sort() method to sort the numbers in descending order.
//Finally, we print the sorted numbers in both ascending and descending order.
//The output will be:
//Copy code
//Ascending order: [1, 2, 5, 8, 9]
//Descending order: [9, 8, 5, 2, 1]
//since the program sorts the numbers [5, 2, 8, 1, 9] in ascending and descending order using the Comparable and Comparator interfaces.
