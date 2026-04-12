package Collectionjavacode;
import java.util.HashMap;
import java.util.Map;

public class SingleOccurrenceElementPrinter {
    public static void main(String[] args) {
        int[] array = {5, 8, 1, 2, 4, 3, 2, 1};
        printSingleOccurrenceElements(array);
    }

    private static void printSingleOccurrenceElements(int[] array) {
        // Create a HashMap to store each element and its count
        Map<Integer, Integer> elementCountMap = new HashMap<>();

        // Iterate through each element in the array
        for (int element : array) {
            // Check if the element is already present in the map
            if (elementCountMap.containsKey(element)) {
                // If yes, increment the count by 1
                elementCountMap.put(element, elementCountMap.get(element) + 1);
            } else {
                // If no, add the element to the map with count 1
                elementCountMap.put(element, 1);
            }
        }

        // Print the single occurrence elements
        System.out.println("Single occurrence elements:");
        for (Map.Entry<Integer, Integer> entry : elementCountMap.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println(entry.getKey());
            }
        }
    }


}

//In this program, we create a HashMap called elementCountMap to store each element and its count.
// We iterate through each element in the array and update the count in the map accordingly.
// Finally, we iterate through the map and print the elements with a count of 1,
// which indicates single occurrence elements. In this case, the output will be:
//Copy code
//Single occurrence elements:
//5
//8
//4
//3