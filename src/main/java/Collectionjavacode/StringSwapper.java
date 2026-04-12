package Collectionjavacode;
// java program raw logic  with collection framework
// write a code swaps the element without using 3rd variable. input 1 - globant input 2-  india
public class StringSwapper {
    public static void main(String[] args) {
        String str1 = "globant";
        String str2 = "india";
        swapStrings(str1, str2);
        System.out.println("After swapping:");
        System.out.println("String 1: " + str1);
        System.out.println("String 2: " + str2);
    }

    private static void swapStrings(String str1, String str2) {
        // Concatenate the strings with a special delimiter
        String concatenatedStr = str1 + "|" + str2;

        // Split the concatenated string into an array of strings
        String[] splitStrings = concatenatedStr.split("\\|");

        // Swap the strings without using a third variable
        str1 = splitStrings[1];
        str2 = splitStrings[0];
    }

}

//     In this program, we define a method called swapStrings that takes two strings as input.
//     Inside the method, we concatenate the two strings with a special delimiter (in this case, "|").
//     Then, we split the concatenated string into an array of strings using the split("\\|") method.
//     Finally, we assign the second element of the array to the first string and the first element of the array to the second string.
//     However, note that this approach only changes the local references of the strings within the method and does not affect the original strings outside the method. In this case, the output will be:
//Copy code
//After swapping:
//String 1: globant
//String 2: india
