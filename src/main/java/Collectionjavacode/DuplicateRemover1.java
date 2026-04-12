package Collectionjavacode;
import java.util.ArrayList;
import java.util.List;

public class DuplicateRemover1 {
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
        List<Integer> uniqueNumbers = new ArrayList<>();

        for (Integer number : numbers) {
            if (!uniqueNumbers.contains(number)) {
                uniqueNumbers.add(number);
            }
        }

        numbers.clear();
        numbers.addAll(uniqueNumbers);
    }

}
// In this program, we create an ArrayList called numbers and add some numbers to it, including duplicates.
//To remove the duplicate numbers, we use another ArrayList called uniqueNumbers to store the unique numbers.
// We iterate through each number in the numbers list and check if it is already present in the uniqueNumbers list using the contains() method.
//  If it is not present, we add it to the uniqueNumbers list.
//Once we have collected all the unique numbers, we clear the numbers list and add all the unique numbers back to it using the addAll() method.
//Finally, we print the unique numbers.
//The output will be:
//Copy code
//Unique numbers: [1, 6, 2, 3, 0, 4]
//since the program removes the duplicate numbers from the list [1, 6, 2, 1, 3, 0, 6, 4] and outputs the unique numbers [1, 6, 2, 3, 0, 4].
