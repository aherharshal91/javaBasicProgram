package Collectionjavacode;
import java.util.ArrayList;
import java.util.List;

public class MissingNumberFinder2 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(6);
        numbers.add(2);
        numbers.add(5);
        numbers.add(7);
        numbers.add(6);
        numbers.add(3);
        numbers.add(10);


        List<Integer> missingNumbers = findMissingNumbers(numbers);


        System.out.println("Missing numbers from the range [1-10]: " + missingNumbers);
    }


    private static List<Integer> findMissingNumbers(List<Integer> numbers) {
        List<Integer> missingNumbers = new ArrayList<>();


        for (int i = 1; i <= 10; i++) {
            if (!numbers.contains(i)) {
                missingNumbers.add(i);
            }
        }


        return missingNumbers;
    }

}
