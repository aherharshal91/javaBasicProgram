package Collectionjavacode;
import java.util.ArrayList;
import java.util.List;
// Java program raw logic  with collection framework
// write a program find missing number from rang [1-10] given array input - {1,6,2,5,7,6,3,10}
public class MissingNumberFinder3 {
    public static void main(String[] args) {
        int[] numbers = {1,6,2,5,7,6,3,10};


        List<Integer> missingNumbers = findMissingNumbers(numbers);


        System.out.println("Missing numbers from the range [1-10]: " + missingNumbers);
    }


    private static List<Integer> findMissingNumbers(int[] numbers) {
        List<Integer> missingNumbers = new ArrayList<>();


        boolean[] visited = new boolean[11];


        for (int number : numbers) {
            visited[number] = true;
        }


        for (int i = 1; i <= 10; i++) {
            if (!visited[i]) {
                missingNumbers.add(i);
            }
        }


        return missingNumbers;
    }

}
