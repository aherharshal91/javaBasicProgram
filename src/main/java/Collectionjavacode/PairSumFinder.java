package Collectionjavacode;
import java.util.HashSet;
import java.util.Set;
// java program raw logic  with collection framework
// write a code how to find all pairs in array of integer whose sum equal to given number input - {5,1,2,7,6,3,4,9}, sum = 6

public class PairSumFinder {
    public static void main(String[] args) {
        int[] array = {5, 1, 2, 7, 6, 3, 4, 9};
        int sum = 6;
        findPairsWithSum(array, sum);
    }

    private static void findPairsWithSum(int[] array, int sum) {
        // Create a Set to store the pairs
        Set<String> pairs = new HashSet<>();

        // Iterate through each element in the array
        for (int i = 0; i < array.length; i++) {
            int currentElement = array[i];
            int target = sum - currentElement;

            // Check if the target exists in the array after the current element
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] == target) {
                    // If the pair is found, add it to the set
                    pairs.add(currentElement + " + " + target);
                }
            }
        }

        // Print the pairs
        System.out.println("Pairs with sum " + sum + ":");
        for (String pair : pairs) {
            System.out.println(pair);
        }
    }

}

//