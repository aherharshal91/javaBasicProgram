package logicalProgram;

import java.util.Arrays;

public class AnagramChecker {
    public static boolean areAnagrams(String str1, String str2) {
        // Remove all whitespace and convert strings to lowercase
        str1 = str1.replaceAll("\\s", "").toLowerCase();
        str2 = str2.replaceAll("\\s", "").toLowerCase();

        // If lengths are not equal, they cannot be anagrams
        if (str1.length() != str2.length()) {
            return false;
        }

        // Convert strings to character arrays
        char[] charArray1 = str1.toCharArray();
        char[] charArray2 = str2.toCharArray();

        // Sort the character arrays
        Arrays.sort(charArray1);
        Arrays.sort(charArray2);

        // Compare sorted arrays
        return Arrays.equals(charArray1, charArray2);
    }

    public static void main(String[] args) {
        String string1 = "keep";
        String string2 = "peek";
        System.out.println("Are \"" + string1 + "\" and \"" + string2 + "\" anagrams? " + areAnagrams(string1, string2));

        String string3 = "cat";
        String string4 = "hat";
        System.out.println("Are \"" + string3 + "\" and \"" + string4 + "\" anagrams? " + areAnagrams(string3, string4));
    }
}
