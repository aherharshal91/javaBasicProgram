package Collectionjavacode;

public class NumberSumCalculator {

    public static void main(String[] args) {
        String input = "h2n9fpn23qk2";
        int sum = calculateNumberSum(input);
        System.out.println("Sum: " + sum);
    }

    private static int calculateNumberSum(String input) {
        int sum = 0;
        StringBuilder numberBuilder = new StringBuilder();

        for (char c : input.toCharArray()) {
            if (Character.isDigit(c)) {
                numberBuilder.append(c);
            } else {
                if (numberBuilder.length() > 0) {
                    sum += Integer.parseInt(numberBuilder.toString());
                    numberBuilder.setLength(0);
                }
            }
        }

        if (numberBuilder.length() > 0) {
            sum += Integer.parseInt(numberBuilder.toString());
        }

        return sum;
    }

}

//  In this program, we define a method called calculateNumberSum that takes a string input as input.
//  Inside the method, we initialize the sum to 0 and create a StringBuilder called numberBuilder to store the digits of the numbers in the string.
//We iterate through each character in the input string using a foreach loop.
// For each character, we check if it is a digit using the Character.isDigit method.
// If it is, we append it to the numberBuilder. If it is not a digit, we check if the numberBuilder is not empty.
// If it is not empty, it means we have encountered the end of a number, so we convert the numberBuilder contents to an integer using Integer.parseInt, add it to the sum, and reset the numberBuilder by setting its length to 0.
//After the loop ends, we check if the numberBuilder is still not empty. If it is not empty, it means there is a number at the end of the string that needs to be added to the sum.
//Finally, we return the sum.
//In this case, the output will be:
//Copy code
//Sum: 36
//since the program calculates the sum of the numbers 2, 9, 23, and 2 present in the string "h2n9fpn23qk2".
