package logicalProgram;
// java program raw logic write a code to check a longest string a palindrome input {"nitin","mamma","jadega", "madamimadam"}
public class LongestPalindrome2 {
    public static void main(String[] args) {
        String[] input = {"nitin", "mamma", "jadega", "madamimadam"};
        String longestPalindrome = findLongestPalindrome(input);
        System.out.println("The longest palindrome is: " + longestPalindrome);
    }

    public static String findLongestPalindrome(String[] strings) {
        String longest = "";
        for (String str : strings) {
            if (isPalindrome(str) && str.length() > longest.length()) {
                longest = str;
            }
        }
        return longest;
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
