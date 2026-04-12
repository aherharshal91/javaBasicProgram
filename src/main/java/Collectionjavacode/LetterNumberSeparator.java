package Collectionjavacode;
import java.util.ArrayList;
import java.util.List;


// java program raw logic  with collection framework
// write a code  which separate the letter and number from string input -h2n9fpn2qk2 output - hnfpnqk2922
public class LetterNumberSeparator {
    public static void main(String[] args) {
        String input = "h2n9fpn2qk2";
        String output = separateLettersAndNumbers(input);
        System.out.println("Output: " + output);
    }

    private static String separateLettersAndNumbers(String input) {
        // Create lists to store the letters and numbers
        List<Character> letters = new ArrayList<>();
        List<Character> numbers = new ArrayList<>();

        // Iterate through each character in the input string
        for (char c : input.toCharArray()) {
            // Check if the character is a letter
            if (Character.isLetter(c)) {
                letters.add(c);
            }
            // Check if the character is a digit
            else if (Character.isDigit(c)) {
                numbers.add(c);
            }
        }

        // Combine the letters and numbers into a single string
        StringBuilder outputBuilder = new StringBuilder();
        for (char letter : letters) {
            outputBuilder.append(letter);
        }
        for (char number : numbers) {
            outputBuilder.append(number);
        }
        String output = outputBuilder.toString();

        return output;
    }

}

// In this program, we define a method called separateLettersAndNumbers that takes a string input as input.
// Inside the method, we create two lists: letters to store the letters, and numbers to store the numbers.
// We iterate through each character in the input string using a foreach loop.
// For each character, we check if it is a letter using the Character.isLetter method.
// If it is, we add it to the letters list. If it is a digit, we add it to the numbers list using the Character.
// isDigit method.
//After separating the letters and numbers, we combine them into a single string using a StringBuilder.
// We iterate through each character in the letters list and append them to the outputBuilder.
// Then, we iterate through each character in the numbers list and append them to the outputBuilder.
// Finally, we convert the StringBuilder to a String and return the output.
//In this case, the output will be:
//Copy code
//Output: hnfpnqk2922
//since the program separates the letters (h, n, f, p, n, q, k) and numbers (2, 9, 2, 2) from the string "h2n9fpn2qk2" and combines them into a single string.
