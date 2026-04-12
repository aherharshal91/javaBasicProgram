package Collectionjavacode;
import java.util.HashSet;
import java.util.Set;

// java program raw logic  with collection framework
// write a program to find out duplicate character in string harsh --> h simple way
public class DuplicateCharacterFinder {
    public static void main(String[] args) {
        String input = "harsh";
        findDuplicateCharacters(input);
    }

    private static void findDuplicateCharacters(String input) {
        // Create a Set to store duplicate characters
        Set<Character> duplicateCharacters = new HashSet<>();
        Set<Character> uniqueCharacters = new HashSet<>();

        // Iterate through each character in the input string
        for (char c : input.toCharArray()) {
            // If the character is already present in the uniqueCharacters set,
            // it is a duplicate and we add it to the duplicateCharacters set
            if (!uniqueCharacters.add(c)) {
                duplicateCharacters.add(c);
            }
        }

        // Print the duplicate characters
        for (char c : duplicateCharacters) {
            System.out.println("Duplicate character: " + c);
        }
    }
}
//In this version, we use two sets: uniqueCharacters to keep track of unique characters encountered so far
// , and duplicateCharacters to store the duplicate characters. We iterate through each character in the
// input string, and if the character is already present in the uniqueCharacters set,
// we add it to the duplicateCharacters set. Finally, we print the duplicate characters found. In this case,
// the output will be "Duplicate character: h" since the character 'h' appears twice in the string "harsh".