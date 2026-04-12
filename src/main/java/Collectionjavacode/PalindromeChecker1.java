package Collectionjavacode;

public class PalindromeChecker1     {
    public static void main(String[] args) {
        String input = "nitin";
        checkPalindrome(input);
    }

    private static void checkPalindrome(String input) {
        // Remove whitespaces from the input string and convert it to lowercase
        String cleanedInput = input.replaceAll("\\s", "").toLowerCase();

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

//In this program, we remove whitespace characters from the input string using replaceAll("\\s", "") and convert it to lowercase.
// Then, we reverse the input string using StringBuilder and compare it with the original string to check if they are equal.
// If they are equal, we conclude that the input string is a palindrome; otherwise, it is not a palindrome.
// In this case, the output will be "mamma is not a palindrome."
// since the reversed string of "mamma" is "ammam", which is not equal to the original string.
