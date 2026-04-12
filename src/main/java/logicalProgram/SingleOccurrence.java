package logicalProgram;

import java.util.HashMap;

// java program raw logic write a code how wap to print single occurrence element from java input {5,8,1,2,4,3,2,1}
public class SingleOccurrence {

    public static void main(String[] args) {
        int[] input = {5, 8, 1, 2, 4, 3, 2, 1};
        printSingleOccurrenceElements(input);
    }

    public static void printSingleOccurrenceElements(int[] array) {
        HashMap<Integer, Integer> frequencyMap = new HashMap<>();

        // Count the frequency of each element
        for (int num : array) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Print elements that occur only once
        System.out.println("Elements that occur only once:");
        for (int num : array) {
            if (frequencyMap.get(num) == 1) {
                System.out.print(num + " ");
            }
        }
    }
}
