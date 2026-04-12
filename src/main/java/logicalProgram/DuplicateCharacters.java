package logicalProgram;

import java.util.HashMap;
import java.util.Map;
// write a program to find out duplicate character in string harsh in java

public class DuplicateCharacters {

    public static void main(String[] args) {
        String input = "harsh";
        findDuplicateCharacters(input);
    }

    public static void findDuplicateCharacters(String str) {
        Map<Character, Integer> charCountMap = new HashMap<>();

        // Count the occurrences of each character
        for (char c : str.toCharArray()) {
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }

        // Print characters with more than one occurrence
        System.out.println("Duplicate characters in the string:");
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }
    }
}
