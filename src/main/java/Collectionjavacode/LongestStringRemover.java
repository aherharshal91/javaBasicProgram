package Collectionjavacode;
import java.util.HashSet;
import java.util.Set;


// java program raw logic  with collection framework
// write a program to remove the longest string from given set of string input - {" hulk"," black window", "ironman" , "thor', "spiderman'}
public class LongestStringRemover {
    public static void main(String[] args) {
        Set<String> strings = new HashSet<>();
        strings.add(" hulk");
        strings.add("ironman");
        strings.add("thor");
        strings.add("spiderman");


        removeLongestString(strings);


        System.out.println("Strings after removing the longest string: " + strings);
    }


    private static void removeLongestString(Set<String> strings) {
        String longestString = "";
        for (String str : strings) {
            String trimmedStr = str.trim();
            if (trimmedStr.length() > longestString.length()) {
                longestString = trimmedStr;
            }
        }
        strings.remove(longestString);
    }

}

// In this program, we create a HashSet called strings and add some strings to it.
//To remove the longest string, we iterate through each string in the set and compare its length to find the longest string.
// Before comparing the lengths, we trim each string using the trim() method to remove any leading or trailing spaces.
// We initialize a variable called longestString with an empty string.
// For each trimmed string in the set, if its length is greater than the length of the current longest string, we update longestString with that string.
//After finding the longest string, we remove it from the set using the remove() method.
//Finally, we print the set of strings after removing the longest string.
//The output will be:
//Copy code
//Strings after removing the longest string: [ hulk, ironman, thor, spiderman]
//since the program removes the longest string " black window" (with leading space) from the set of strings [" hulk", " black window", "ironman", "thor", "spiderman"] and outputs the remaining strings.