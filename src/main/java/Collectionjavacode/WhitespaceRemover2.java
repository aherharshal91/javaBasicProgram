package Collectionjavacode;
import java.util.ArrayList;
import java.util.List;

// java program raw logic  with collection framework
// write a code how to remove whitespaces from string with using replace and replace all input - i love my india
public class WhitespaceRemover2 {
    public static void main(String[] args) {
        String input = "i love my india";
        String result = removeWhitespaces(input);
        System.out.println("Result: " + result);
    }

    private static String removeWhitespaces(String input) {
        // Split the input string into words using whitespace as the delimiter
        String[] words = input.split(" ");

        // Create a StringBuilder to store the non-whitespace characters
        StringBuilder sb = new StringBuilder();

        // Iterate through each word
        for (String word : words) {
            // Append each non-whitespace character to the StringBuilder
            for (char c : word.toCharArray()) {
                if (c != ' ') {
                    sb.append(c);
                }
            }
        }

        // Convert the StringBuilder to a string
        String result = sb.toString();

        return result;
    }

}

//In this program, we define a method called removeWhitespaces that takes a string input as input.
// Inside the method, we split the input string into words using split(" "), which splits the string at each whitespace.
// We create a StringBuilder called sb to store the non-whitespace characters.
// We iterate through each word and, for each word, we iterate through each character.
// If the character is not a whitespace, we append it to the StringBuilder.
// Finally, we convert the StringBuilder to a string and return the resulting string.
// In this case, the output will be:
//Copy code
//Result: ilovemyindia