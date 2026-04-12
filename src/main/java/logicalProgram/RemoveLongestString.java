package logicalProgram;

import java.util.HashSet;
import java.util.Set;

public class RemoveLongestString {

    public static void main(String[] args) {
        // Initialize the set with given strings
        Set<String> stringSet = new HashSet<>();
        stringSet.add("hulk");
        stringSet.add("black window");
        stringSet.add("ironman");
        stringSet.add("thor");
        stringSet.add("spiderman");

        // Find the longest string
        String longestString = "";
        for (String str : stringSet) {
            if (str.length() > longestString.length()) {
                longestString = str;
            }
        }

        // Remove the longest string
        stringSet.remove(longestString);

        // Print the updated set
        System.out.println("Updated set after removing the longest string: " + stringSet);
    }
}
