package Collectionjavacode;
// java program raw logic  with collection framework
// write a code how to remove whitespaces from string without using replace and replace all input - i love my india
public class    WhitespaceRemover {
    public static void main(String[] args) {
        String input = "i love my india";
        String trimmedString = removeWhitespaces(input);
        System.out.println("String without whitespaces: " + trimmedString);
    }

    private static String removeWhitespaces(String input) {
        // Convert the string to a character array
        char[] charArray = input.toCharArray();

        // Create a StringBuilder to store the characters without whitespaces
        StringBuilder stringBuilder = new StringBuilder();

        // Iterate through each character in the character array
        for (char c : charArray) {
            // Check if the character is a whitespace
            if (c != ' ' && c != '\t' && c != '\n' && c != '\r') {
                // If it is not a whitespace, append it to the StringBuilder
                stringBuilder.append(c);
            }
        }

        // Convert the StringBuilder back to a string
        String trimmedString = stringBuilder.toString();

        return trimmedString;
    }

}


// In this program, we define a method called removeWhitespaces that takes a string input as input.
// Inside the method, we convert the string to a character array using toCharArray().
// Then, we create a StringBuilder called stringBuilder to store the characters without whitespaces.
// We iterate through each character in the character array
// and check if it is a whitespace character (space, tab, newline, or carriage return).
// If it is not a whitespace character, we append it to the stringBuilder.
// Finally, we convert the StringBuilder back to a string using toString() and return the trimmed string.
// In this case, the output will be:
//Copy code
//String without whitespaces: ilovemyindia
//since the whitespaces in the string "i love my india" are removed to form "ilovemyindia".