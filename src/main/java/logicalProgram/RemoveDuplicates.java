package logicalProgram;

import java.util.ArrayList;
// java program raw logic write a program to remove the duplicate number from arraylist without using set input - {1,6,2,1,3,0,6,4}
public class RemoveDuplicates {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(6);
        numbers.add(2);
        numbers.add(1);
        numbers.add(3);
        numbers.add(0);
        numbers.add(6);
        numbers.add(4);

        ArrayList<Integer> result = removeDuplicates(numbers);
        System.out.println(result);
    }

    public static ArrayList<Integer> removeDuplicates(ArrayList<Integer> list) {
        ArrayList<Integer> uniqueList = new ArrayList<>();
        for (Integer number : list) {
            if (!uniqueList.contains(number)) {
                uniqueList.add(number);
            }
        }
        return uniqueList;
    }
}
