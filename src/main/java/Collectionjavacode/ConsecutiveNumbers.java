package Collectionjavacode;
// java program raw logic  with collection framework
// write a code to print globant when three consecutive number appear  input - {12,13,15,14,17,18,19,20}
public class ConsecutiveNumbers {

    public static void main(String[] args) {
        int[] input = {12, 13, 15, 14, 17, 18, 19, 20};
        printGlobant(input);
    }

    private static void printGlobant(int[] input) {
        // Iterate through the array until the third-to-last element
        for (int i = 0; i < input.length - 2; i++) {
            // Check if the current element and the next two elements are consecutive
            if (input[i] + 1 == input[i + 1] && input[i] + 2 == input[i + 2]) {
                System.out.println("globant");
            }
        }
    }

}

// In this program, we define a method called printGlobant that takes an integer array input as input.
// Inside the method, we use a loop to iterate through the array until the third-to-last element.
// For each element, we check if it and the next two elements are consecutive. If they are, we print "globant".
// In this case, the output will be:
//Copy code
//globant
//since the numbers 17, 18, and 19 in the array {12, 13, 15, 14, 17, 18, 19, 20} are consecutive.