package Collectionjavacode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// java program raw logic  with collection framework
// write a program to remove the duplicate number from arraylist with using set input - {1,6,2,1,3,0,6,4}
public class DuplicateRemover2 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(6);
        numbers.add(2);
        numbers.add(1);
        numbers.add(3);
        numbers.add(0);
        numbers.add(6);
        numbers.add(4);


        removeDuplicates(numbers);


        System.out.println("Unique numbers: " + numbers);
    }


    private static void removeDuplicates(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        numbers.clear();
        numbers.addAll(uniqueNumbers);
    }

}

// In this program, we create an ArrayList called numbers and add some numbers to it, including duplicates.
//To remove the duplicate numbers, we create a HashSet called uniqueNumbers and pass the numbers list as input to its constructor.
// A HashSet is a collection that does not allow duplicate elements. By passing the numbers list to the HashSet constructor, it automatically removes any duplicate elements.
//We then clear the numbers list and add all the unique numbers back to it using the addAll() method.
//Finally, we print the unique numbers.
//The output will be:
//Copy code
//Unique numbers: [0, 1, 2, 3, 4, 6]
//since the program removes the duplicate numbers from the list [1, 6, 2, 1, 3, 0, 6, 4] using a HashSet and outputs the unique numbers [0, 1, 2, 3, 4, 6].