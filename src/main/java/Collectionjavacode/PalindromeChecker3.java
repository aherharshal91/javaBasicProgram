package Collectionjavacode;

public class PalindromeChecker3 {
    public static void main(String[] args) {
        String input = "12321";
        checkPalindrome(input);
    }

    private static void checkPalindrome(String input) {
        // Remove whitespaces from the input string and convert it to lowercase
        String cleanedInput = input.replaceAll("\\s", "");

        // Reverse the input string
        String reversedInput = new StringBuilder(cleanedInput).reverse().toString();

        // Check if the reversed string is equal to the original string
        if (cleanedInput.equals(reversedInput)) {
            System.out.println(input + " is a palindrome.");
        } else {
            System.out.println(input + " is not a palindrome.");
        }
    }

}
