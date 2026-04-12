package Collectionjavacode;

public class CharacterCount {
    public static void main(String[] args) {
        String input = "globant india pune";
        char character = 'i';
        int count = countOccurrence(input, character);
        System.out.println("Count of '" + character + "' in the string: " + count);
    }

    private static int countOccurrence (String input, char character) {
        // Convert the character to lowercase
        character = Character.toLowerCase(character);

        // Initialize the count variable
        int count = 0;

        // Iterate through each character in the input string
        for (char c : input.toCharArray()) {
            // Convert the current character to lowercase and compare it with the given character
            if (Character.toLowerCase(c) == character) {
                // If they are equal, increment the count
                count++;
            }
        }

        return count;
    }

}

// In this program, we convert the given character to lowercase using Character.toLowerCase(character).
// Then, we initialize the count variable to 0.
// Next, we iterate through each character in the input string using input.toCharArray().
// Inside the loop, we convert the current character to lowercase and compare it with the given character.
// If they are equal, we increment the count.
// Finally, we return the count of occurrences of the given character.
// In this case, the output will be "Count of 'i' in the string: 2" since the character 'i' appears twice in the string "globant india pune".
