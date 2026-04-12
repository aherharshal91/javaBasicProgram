package Collectionjavacode;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// java program raw logic  with collection framework
// write a code  which do sum of number present into string input -h2n9fpn23qk2
public class NumberSum {
    public static void main(String[] args) {
        String input = "h2n9fpn23qk2";
        int sum = calculateNumberSum(input);
        System.out.println("Sum: " + sum);
    }

    private static int calculateNumberSum(String input) {
        // Create a regular expression pattern to match numbers
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(input);

        int sum = 0;

        // Iterate through each number found in the input string
        while (matcher.find()) {
            String numberString = matcher.group();
            int number = Integer.parseInt(numberString);
            sum += number;
        }

        return sum;
    }

}

// In this program, we define a method called calculateNumberSum that takes a string input as input.
// Inside the method, we create a regular expression pattern \\d+ to match one or more digits.
// We use a Matcher object to find matches of this pattern in the input string.
//We initialize a variable sum to 0 to store the running sum of the numbers found in the input.
// We iterate through each number found in the input string using a while loop and the find method of the Matcher object.
// For each number found, we extract the number as a string using the group method of the Matcher object.
// We then parse the number string to an int using Integer.parseInt, and add it to the sum.
//Finally, we return the sum.
//In this case, the output will be:
//Copy code
//Sum: 36
//since the program finds the numbers 2, 9, 23, and 2 in the string "h2n9fpn23qk2" and calculates their sum.
