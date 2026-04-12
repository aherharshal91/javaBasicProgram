package logicalProgram;
// java program raw logic write a code find frequency of each char in string (same character should't be print twice)
import java.util.HashMap;
import java.util.Map;

public class CharacterFrequency {
    public static void main(String[] args) {
        String input = "yourStringHere"; // Replace with your input string
        Map<Character, Integer> frequencyMap = new HashMap<>();

        // Calculate frequency of each character
        for (char c : input.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        // Print each character and its frequency
        for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
