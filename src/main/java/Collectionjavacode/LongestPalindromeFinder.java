package Collectionjavacode;
import java.util.Arrays;

// java program raw logic  with collection framework
// write a code to check a longest string a palindrome input {"nitin","mamma","jadega", "madamimadam"}

public class LongestPalindromeFinder {

    public static void main(String[] args) {
        String[] input = {"nitin", "mamma", "jadega", "madamimadam"};
        findLongestPalindrome(input);
    }

    private static void findLongestPalindrome(String[] input) {
        String longestPalindrome = "";

        for (String str : input) {
            // Check if the current string is a palindrome
            if (isPalindrome(str) && str.length() > longestPalindrome.length()) {
                longestPalindrome = str;
            }
        }

        if (longestPalindrome.isEmpty()) {
            System.out.println("No palindrome found in the input.");
        } else {
            System.out.println("Longest palindrome: " + longestPalindrome);
        }
    }

    private static boolean isPalindrome(String str) {
        // Remove whitespaces from the input string and convert it to lowercase
        String cleanedStr = str.replaceAll("\\s", "").toLowerCase();

        // Reverse the input string
        String reversedStr = new StringBuilder(cleanedStr).reverse().toString();

        // Check if the reversed string is equal to the original string
        return cleanedStr.equals(reversedStr);
    }

}

// In this program, we iterate through each string in the input array.
// For each string, we check if it is a palindrome by using the isPalindrome method.
// If it is a palindrome and its length is greater than the current longest palindrome string, we update the longestPalindrome variable.
// Finally, we print the longest palindrome string found.
// In this case, the output will be "Longest palindrome: madamimadam" since "madamimadam" is the longest palindrome string in the given input array.
