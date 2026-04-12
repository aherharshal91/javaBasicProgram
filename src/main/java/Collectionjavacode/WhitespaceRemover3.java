package Collectionjavacode;

public class WhitespaceRemover3 {
    public static void main(String[] args) {
        String input = "i love my india";
        String result = removeWhitespaces(input);
        System.out.println("Result: " + result);
    }

    private static String removeWhitespaces(String input) {
        // Remove whitespaces using the replaceAll method
        String result = input.replaceAll(" ", "");

        return result;
    }

}

// In this program, we define a method called removeWhitespaces that takes a string input as input.
// Inside the method, we use the replaceAll method on the input string and provide a regular expression pattern to match the whitespace characters (in this case, a single space).
// We replace all occurrences of the whitespace character with an empty string, effectively removing the whitespaces from the string.
// Finally, we return the resulting string. In this case, the output will be:
//Copy code
//Result: ilovemyindia
//since the whitespace characters are removed from the string "i love my india" using the replaceAll method.