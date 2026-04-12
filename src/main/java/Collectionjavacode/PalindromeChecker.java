package Collectionjavacode;
import java.util.*;
// java program raw logic  with collection framework
// write a code to check a string a palindrome or not input  - mamma and nitin output nitin is palindrome

public class PalindromeChecker {
    public static void main(String[] args) {
        String input = "mamma";
        boolean isPalindrome = checkPalindrome(input);

        if (isPalindrome) {
            System.out.println(input + " is a palindrome.");
        } else {
            System.out.println(input + " is not a palindrome.");
        }
    }

    private static boolean checkPalindrome(String input) {
        // Remove whitespaces and convert the input string to lowercase
        String processedInput = input.replaceAll("\\s", "").toLowerCase();

        // Convert the processed input string to a character array
        char[] charArray = processedInput.toCharArray();

        // Use a Deque to check for palindrome property
        Deque<Character> deque = new ArrayDeque<>();

        // Add characters from the front and end of the deque
        for (char c : charArray) {
            deque.add(c);
        }

        // Check if the deque is a palindrome
        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) {
                return false;
            }
        }

        return true;
    }


}

//In this program, we remove whitespace characters from the input string using replaceAll("\\s", "")
// and convert it to lowercase. Then, we convert the processed input string to a character array.
// We use a Deque (double-ended queue) to check for the palindrome property.
// We add characters from the front and end of the deque.
// Finally, we compare characters from the front and end of the deque, removing them if they are equal.
// If any pair of characters are not equal, the string is not a palindrome.
// If the deque becomes empty or contains only one character, the string is a palindrome.
// In this case, the output will be "mamma is not a palindrome." since "mamma" is not a palindrome.