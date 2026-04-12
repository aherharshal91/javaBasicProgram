package Collectionjavacode;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

// java program raw logic  with collection framework
// write a program to find 2nd largest number from given array input - {15,16,52,89,93,20,87,42} note - convert array -> treeset- > arraylist
public class SecondLargestNumberFinder {
    public static void main(String[] args) {
        int[] numbers = {15, 16, 52, 89, 93, 20, 87, 42};


        int secondLargest = findSecondLargest(numbers);


        System.out.println("Second largest number: " + secondLargest);
    }


    private static int findSecondLargest(int[] numbers) {
        TreeSet<Integer> numberSet = new TreeSet<>();
        for (int number : numbers) {
            numberSet.add(number);
        }


        List<Integer> numberList = new ArrayList<>(numberSet);
        int size = numberList.size();


        return numberList.get(size - 2);
    }


}

// In this program, we define an array called numbers with the given numbers.
//To find the 2nd largest number, we first convert the array to a TreeSet called numberSet.
// A TreeSet is a sorted set that stores unique elements in ascending order.
//We then create an ArrayList called numberList and initialize it with the elements of the numberSet.
// Since TreeSet stores elements in sorted order, the numberList will also contain the numbers in ascending order.
//To find the 2nd largest number, we get the size of the numberList using the size() method.
// Since the index starts from 0, the 2nd largest number will be at index size - 2 in the numberList.
//Finally, we return the 2nd largest number.
//The output will be:
//Copy code
//Second largest number: 89
//since the program finds the 2nd largest number from the array {15, 16, 52, 89, 93, 20, 87, 42} and outputs 89.
