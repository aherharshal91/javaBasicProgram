package Collectionjavacode;
// java program raw logic  with collection framework
// write a code  that convert first letter in capital letter input - i love my india
public class CapitalizeFirstLetter {

    public static void main(String[] args) {
        String input = "i love my india";
        String result = capitalizeFirstLetter(input);
        System.out.println("Result: " + result);
    }

    private static String capitalizeFirstLetter(String input) {
        // Split the input string into words
        String[] words = input.split(" ");

        // Create a StringBuilder to store the modified string
        StringBuilder resultBuilder = new StringBuilder();

        // Iterate through each word
        for (String word : words) {
            // Capitalize the first letter of the word
            char firstLetter = Character.toUpperCase(word.charAt(0));

            // Append the capitalized letter and the rest of the word to the result
            resultBuilder.append(firstLetter).append(word.substring(1)).append(" ");
        }

        // Remove the trailing whitespace
        resultBuilder.setLength(resultBuilder.length() - 1);

        return resultBuilder.toString();
    }

}

// In this program, we define a method called capitalizeFirstLetter that takes a string input as input.
// Inside the method, we split the input string into words using a space as the delimiter.
// We create a StringBuilder called resultBuilder to store the modified string.
// We iterate through each word and capitalize the first letter of the word using the toUpperCase method.
// We then append the capitalized letter and the rest of the word to the resultBuilder, along with a space.
// Finally, we remove the trailing whitespace from the resultBuilder and return the resulting string.
// In this case, the output will be:
//Copy code
//Result: I Love My India
//since the first letter of each word in the string "i love my india" is converted to uppercase.