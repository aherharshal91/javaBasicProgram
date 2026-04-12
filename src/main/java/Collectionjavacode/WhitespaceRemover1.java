package Collectionjavacode;
import java.util.ArrayList;
import java.util.List;

public class WhitespaceRemover1 {
    public static void main(String[] args) {
        String input = "i love my india";
        String result = removeWhitespaces(input);
        System.out.println("Result: " + result);
    }

    private static String removeWhitespaces(String input) {
        // Convert the string to a character array
        char[] charArray = input.toCharArray();

        // Create a list to store non-whitespace characters
        List<Character> characters = new ArrayList<>();

        // Iterate through each character in the array
        for (char c : charArray) {
            // Check if the character is not a whitespace
            if (c != ' ') {
                // If it is not a whitespace, add it to the list
                characters.add(c);
            }
        }

        // Convert the list to a char array
        char[] resultArray = new char[characters.size()];
        for (int i = 0; i < characters.size(); i++) {
            resultArray[i] = characters.get(i);
        }

        // Create a new String from the char array
        String result = new String(resultArray);

        return result;
    }

}
