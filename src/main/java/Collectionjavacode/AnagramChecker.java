package Collectionjavacode;
import java.util.Arrays;

// java program raw logic  with collection framework
// write a code how to check two string are anagram input  - 1. keep and peek  2. cat and hat
public class AnagramChecker {

    public static void main(String[] args) {
        String str1 = "keep";
        String str2 = "peek";
        boolean isAnagram = checkAnagram(str1, str2);
        System.out.println("Are '" + str1 + "' and '" + str2 + "' anagrams? " + isAnagram);

        str1 = "cat";
        str2 = "hat";
        isAnagram = checkAnagram(str1, str2);
        System.out.println("Are '" + str1 + "' and '" + str2 + "' anagrams? " + isAnagram);
    }

    private static boolean checkAnagram(String str1, String str2) {
        // Remove whitespaces from the input strings and convert them to lowercase
        String cleanStr1 = str1.replaceAll("\\s", "").toLowerCase();
        String cleanStr2 = str2.replaceAll("\\s", "").toLowerCase();

        // Convert the strings to character arrays
        char[] charArray1 = cleanStr1.toCharArray();
        char[] charArray2 = cleanStr2.toCharArray();

        // Sort the character arrays
        Arrays.sort(charArray1);
        Arrays.sort(charArray2);

        // Check if the sorted character arrays are equal
        return Arrays.equals(charArray1, charArray2);
    }

}

// In this program, we remove whitespace characters from the input strings using replaceAll("\\s", "")
// and convert them to lowercase. Then, we convert the strings to character arrays using toCharArray().
// Next, we sort the character arrays using Arrays.sort().
// Finally, we check if the sorted character arrays are equal using Arrays.equals().
// If they are equal, we conclude that the two strings are anagrams; otherwise,
// they are not anagrams. In the given examples, the output will be:
//Copy code
//Are 'keep' and 'peek' anagrams? true
//Are 'cat' and 'hat' anagrams? false
