package logicalProgram;
// java program raw logic write a code to check a string a palindrome or not input  - 12321 output
public class PalindromeChecker1 {

    public static void main(String[] args) {
        String input = "12321";
        if (isPalindrome(input)) {
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }
    }

    public static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
