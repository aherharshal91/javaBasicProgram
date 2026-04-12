package logicalProgram;
// java program raw logic write a code to check a string a palindrome or not input  - mamma and nitin output nitin is palindrome
public class PalindromeChecker {

    public static void main(String[] args) {
        String[] inputs = {"mamma", "nitin"};

        for (String input : inputs) {
            if (isPalindrome(input)) {
                System.out.println(input + " is a palindrome");
            } else {
                System.out.println(input + " is not a palindrome");
            }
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
