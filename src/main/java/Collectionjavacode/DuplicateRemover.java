package Collectionjavacode;
import java.util.ArrayList;
import java.util.List;

// java program raw logic  with collection framework
// write a program to remove the duplicate number from arraylist without using set input - {1,6,2,1,3,0,6,4}
public class DuplicateRemover {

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


        System.out.println("Original list: " + numbers);


        List<Integer> uniqueNumbers = removeDuplicates(numbers);


        System.out.println("List after removing duplicates: " + uniqueNumbers);
    }


    private static List<Integer> removeDuplicates(List<Integer> numbers) {
        List<Integer> uniqueNumbers = new ArrayList<>();


        for (int number : numbers) {
            if (!uniqueNumbers.contains(number)) {
                uniqueNumbers.add(number);
            }
        }


        return uniqueNumbers;
    }

}
// In this program, we create an ArrayList called numbers and add some numbers to it.
//To remove duplicate numbers from the list, we define a method called removeDuplicates which takes an ArrayList of integers as input.
//Inside the method, we create another ArrayList called uniqueNumbers to store the unique numbers.
//We then iterate through each number in the numbers list.
// For each number, we check if it is already present in the uniqueNumbers list using the contains() method.
// If the number is not present, we add it to the uniqueNumbers list.
//Finally, we return the uniqueNumbers list.
//In the main method, we call the removeDuplicates method, passing in the numbers list.
// We store the result in uniqueNumbers and print both the original list and the list after removing duplicates.
//The output will be:
//Copy code
//Original list: [1, 6, 2, 1, 3, 0, 6, 4]
//List after removing duplicates: [1, 6, 2, 3, 0, 4]
//since the program removes the duplicate numbers from the list [1, 6, 2, 1, 3, 0, 6, 4] and returns a new list containing the unique numbers.
