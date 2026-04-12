package Collectionjavacode;
import java.util.ArrayList;
import java.util.List;

// java program raw logic  with collection framework
// write a program to check given number present into array list or not input - {1,6,2,9,3,0,2,4} number to be check 5 and 9
public class NumberChecker {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(6);
        numbers.add(2);
        numbers.add(9);
        numbers.add(3);
        numbers.add(0);
        numbers.add(2);
        numbers.add(4);


        int number1 = 5;
        int number2 = 9;


        // Check if the numbers are present in the list
        boolean isNumber1Present = numbers.contains(number1);
        boolean isNumber2Present = numbers.contains(number2);


        System.out.println("Number " + number1 + " is present: " + isNumber1Present);
        System.out.println("Number " + number2 + " is present: " + isNumber2Present);
    }


}

// In this program, we create an ArrayList called numbers and add some numbers to it.
//We then define two numbers, number1 and number2, that we want to check if they are present in the list.
//To check if a number is present in the list, we use the contains() method of the ArrayList.
// The contains() method returns true if the specified element is present in the list, and false otherwise.
//We use the contains() method to check if number1 and number2 are present in the numbers list,
// and store the results in boolean variables isNumber1Present and isNumber2Present, respectively.
//Finally, we print the results indicating whether the numbers are present in the list or not.
//The output will be:
//Copy code
//Number 5 is present: false
//Number 9 is present: true
//since the program checks if the numbers 5 and 9 are present in the list [1, 6, 2, 9, 3, 0, 2, 4].
