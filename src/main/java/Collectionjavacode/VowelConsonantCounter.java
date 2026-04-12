package Collectionjavacode;
import java.util.HashSet;
import java.util.Set;

// java program raw logic  with collection framework
// write a code how to calculate the number of vowels and consonants in string input - mulik
public class VowelConsonantCounter {

    public static void main(String[] args) {
        String input = "mulik";
        countVowelsAndConsonants(input);
    }

    private static void countVowelsAndConsonants(String input) {
        // Convert the string to lowercase
        String lowercaseInput = input.toLowerCase();

        // Create a set of vowels
        Set<Character> vowels = new HashSet<>();
        vowels.add('a');
        vowels.add('e');
        vowels.add('i');
        vowels.add('o');
        vowels.add('u');

        // Initialize counters for vowels and consonants
        int vowelCount = 0;
        int consonantCount = 0;

        // Iterate through each character in the string
        for (char c : lowercaseInput.toCharArray()) {
            // Check if the character is a letter
            if (Character.isLetter(c)) {
                // If it is a vowel, increment the vowel count
                if (vowels.contains(c)) {
                    vowelCount++;
                } else {
                    // Otherwise, increment the consonant count
                    consonantCount++;
                }
            }
        }

        System.out.println("Number of vowels: " + vowelCount);
        System.out.println("Number of consonants: " + consonantCount);
    }

}

// in this program, we convert the input string to lowercase using toLowerCase().
// Then, we create a set called vowels to store the vowels.
// We initialize counters for vowels and consonants to 0.
// Next, we iterate through each character in the string and check if it is a letter using Character.isLetter(c).
// If it is a letter, we check if it is a vowel by checking if it exists in the vowels set.
// If it is a vowel, we increment the vowel count; otherwise, we increment the consonant count.
// Finally, we print the number of vowels and consonants found. In this case, the output will be:
//Copy code
//Number of vowels: 2
//Number of consonants: 3
//since the string "mulik" has 2 vowels ('u' and 'i') and 3 consonants ('m', 'l', and 'k').