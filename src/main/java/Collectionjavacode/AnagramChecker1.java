package Collectionjavacode;

import java.util.Arrays;

public class AnagramChecker1 {

    public static void main(String[] args) {
        String str1 = "keep";
        String str2 = "peek";
        boolean isAnagram1 = checkAnagram(str1, str2);
        System.out.println(str1 + " and " + str2 + " are anagrams: " + isAnagram1);

        String str3 = "cat";
        String str4 = "hat";
        boolean isAnagram2 = checkAnagram(str3, str4);
        System.out.println(str3 + " and " + str4 + " are anagrams: " + isAnagram2);
    }

    private static boolean checkAnagram(String str1, String str2) {
        // Remove whitespaces from the input strings and convert them to lowercase
        String cleanedStr1 = str1.replaceAll("\\s", "").toLowerCase();
        String cleanedStr2 = str2.replaceAll("\\s", "").toLowerCase();

        // Check if the lengths of both strings are equal
        if (cleanedStr1.length() != cleanedStr2.length()) {
            return false;
        }

        // Convert the strings to character arrays
        char[] charArray1 = cleanedStr1.toCharArray();
        char[] charArray2 = cleanedStr2.toCharArray();

        // Sort the character arrays
        Arrays.sort(charArray1);
        Arrays.sort(charArray2);

        // Check if the sorted arrays are equal
        return Arrays.equals(charArray1, charArray2);
    }

}
