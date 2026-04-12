package Collectionjavacode;
import java.util.HashMap;
import java.util.Map;

//  java program raw logic  with collection framework
//  write a program to find maximum repeating character from string input (globant india) output i
public class MaximumRepeatingCharacterFinder {
    public static void main(String[] args) {
        String input = "globant india";
        findMaximumRepeatingCharacter(input);
    }

    private static void findMaximumRepeatingCharacter(String input) {
        // Remove whitespaces from the input string
        String inputWithoutSpaces = input.replaceAll("\\s", "");

        // Create a HashMap to store each character and its count
        Map<Character, Integer> charCountMap = new HashMap<>();

        // Convert the string to character array
        char[] charArray = inputWithoutSpaces.toCharArray();

        // Iterate through each character in the array
        for (char c : charArray) {
            // Check if the character is already present in the map
            if (charCountMap.containsKey(c)) {
                // If yes, increment the count by 1
                charCountMap.put(c, charCountMap.get(c) + 1);
            } else {
                // If no, add the character to the map with count 1
                charCountMap.put(c, 1);
            }
        }

        // Find the maximum repeating character
        char maxRepeatingChar = ' ';
        int maxRepeatingCount = 0;

        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            if (entry.getValue() > maxRepeatingCount) {
                maxRepeatingChar = entry.getKey();
                maxRepeatingCount = entry.getValue();
            }
        }

        System.out.println("Maximum repeating character: \"" + maxRepeatingChar + "\"");
    }

}

//In this program, we remove whitespace characters from the input string using replaceAll("\\s", "").
// Then, we create a HashMap to store each character and its count.
// We iterate through each character in the string, updating the count in the map accordingly.
// Finally, we find the maximum repeating character by iterating through the map and comparing the counts.
// In this case, the output will be "Maximum repeating character: "i"" since 'i' appears twice,
// which is the maximum repetition in the string "globant india".
