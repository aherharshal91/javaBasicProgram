package Collectionjavacode;
import java.util.LinkedHashMap;
import java.util.Map;


// java program raw logic  with collection framework
// write a code to check non repeated character string input - harsh

public class NonRepeatedCharacterChecker {
    public static void main(String[] args) {
        String input = "harsh";
        checkNonRepeatedCharacters(input);
    }

    private static void checkNonRepeatedCharacters(String input) {
        // Create a LinkedHashMap to preserve the order of characters
        Map<Character, Integer> charCountMap = new LinkedHashMap<>();

        // Convert the string to character array
        char[] charArray = input.toCharArray();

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

        // Find the first non-repeated character
        Character nonRepeatedChar = null;

        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            if (entry.getValue() == 1) {
                nonRepeatedChar = entry.getKey();
                break;
            }
        }

        if (nonRepeatedChar != null) {
            System.out.println("First non-repeated character: " + nonRepeatedChar);
        } else {
            System.out.println("No non-repeated character found in the input.");
        }
    }


}

// In this program, we create a LinkedHashMap called charCountMap to store each character and its count.
// We iterate through each character in the input string and update the count in the map accordingly.
// After that, we iterate through the map to find the first non-repeated character (
// i.e., the character with a count of 1). If a non-repeated character is found, we print it; otherwise,
// we indicate that no non-repeated character is found in the input.
// In this case, the output will be "First non-repeated character: a" since 'a' is the first non-repeated character in the string "harsh"

