package Collectionjavacode;
import java.util.HashMap;
import java.util.Map;
// java program raw logic  with collection framework
// write a code find frequency of each char in string (same character should't be print twice)
public class CharacterFrequency {
    public static void main(String[] args) {
        String input = "hello world";
        printCharacterFrequencies(input);
    }

    private static void printCharacterFrequencies(String input) {
        // Create a map to store the frequency of each character
        Map<Character, Integer> frequencyMap = new HashMap<>();

        // Iterate through each character in the input string
        for (char c : input.toCharArray()) {
            // Check if the character is already present in the map
            if (frequencyMap.containsKey(c)) {
                // If it is present, increment the frequency by 1
                frequencyMap.put(c, frequencyMap.get(c) + 1);
            } else {
                // If it is not present, add it to the map with a frequency of 1
                frequencyMap.put(c, 1);
            }
        }

        // Print the frequency of each character
        for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }

}

// In this program, we define a method called printCharacterFrequencies that takes a string input as input.
// Inside the method, we create a map called frequencyMap to store the frequency of each character.
// We iterate through each character in the input string using a foreach loop.
// For each character, we check if it is already present in the map using the containsKey method.
// If it is present, we increment the frequency by 1 using the put method.
// If it is not present, we add it to the map with a frequency of 1.
// Finally, we iterate through the entries of the map using a for-each loop and print the character along with its frequency. This gives us the desired output of the frequency of each character in the string, without printing the same character twice. In this case, the output will be:
//Copy code
//h - 1
//e - 1
//l - 3
//o - 2
//  - 1
//w - 1
//r - 1
//d - 1