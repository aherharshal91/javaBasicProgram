package Collectionjavacode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class NumberOccurrenceChecker1 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(6);
        numbers.add(2);
        numbers.add(9);
        numbers.add(3);
        numbers.add(10);
        numbers.add(62);
        numbers.add(49);
        numbers.add(3);
        numbers.add(13);
        numbers.add(2);
        numbers.add(12);
        numbers.add(93);
        numbers.add(3);


        int numberToCheck = 3;


        // Count the occurrences of the number
        int occurrenceCount = countOccurrences(numbers, numberToCheck);


        // Check if the number occurs more than once
        boolean isNumberRepeated = occurrenceCount > 1;


        System.out.println("Number " + numberToCheck + " occurs more than once: " + isNumberRepeated);
    }


    private static int countOccurrences(List<Integer> numbers, int numberToCheck) {
        Map<Integer, Integer> occurrenceMap = new HashMap<>();


        for (int number : numbers) {
            occurrenceMap.put(number, occurrenceMap.getOrDefault(number, 0) + 1);
        }


        return occurrenceMap.getOrDefault(numberToCheck, 0);
    }

}

// In this program, we create an ArrayList called numbers and add some numbers to it.
//We then define the number numberToCheck that we want to check for its occurrence in the list.
//To count the occurrences of the number, we use a Map called occurrenceMap.
// We iterate through each number in the numbers list and update the count in the occurrenceMap.
// We use the getOrDefault() method to get the current count of the number and increment it by 1.
//We then use the getOrDefault() method again to get the occurrence count of the numberToCheck from the occurrenceMap.
//  If the number is not present in the map, the method returns 0.
//Finally, we check if the occurrence count of the number is greater than 1, indicating that it occurs more than once in the list.
//The output will be:
//Copy code
//Number 3 occurs more than once: true
//since the program checks if the number 3 occurs more than once in the list [1, 6, 2, 9, 3, 10, 62, 49, 3, 13, 2, 12, 93, 3].