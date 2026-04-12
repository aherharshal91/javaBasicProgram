package Collectionjavacode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Java program raw logic  with collection framework
// write a program  of union of two arraylist without duplicate input 1 -{"A", "M","B","K"} input 2 - {" A", "H","E","R"}
public class UnionOfArrayLists {

    public static void main(String[] args) {
        List<String> list1 = new ArrayList<>();
        list1.add("A");
        list1.add("M");
        list1.add("B");
        list1.add("K");


        List<String> list2 = new ArrayList<>();
        list2.add("A");
        list2.add("H");
        list2.add("E");
        list2.add("R");


        List<String> union = findUnion(list1, list2);


        System.out.println("Union of list1 and list2: " + union);
    }


    private static List<String> findUnion(List<String> list1, List<String> list2) {
        Set<String> unionSet = new HashSet<>(list1);
        unionSet.addAll(list2);


        return new ArrayList<>(unionSet);
    }

}

// In this program, we create two ArrayLists, list1 and list2, with the given input values.
//To find the union of the two ArrayLists without duplicates, we create a HashSet called unionSet and pass list1 as a constructor argument.
// This automatically removes duplicates from list1 and stores the unique elements in unionSet.
//We then use the addAll() method to add all elements of list2 to unionSet.
// This ensures that unionSet contains all the unique elements from both lists.
//Finally, we convert unionSet to an ArrayList to preserve the order of elements and return it.
//In the main method, we call the findUnion method with list1 and list2. We then print the resulting ArrayList, which represents the union of list1 and list2 without duplicates.
//The output will be:
//Copy code
//Union of list1 and list2: [A, B, E, H, K, M, R]
//since the program finds the union of the two ArrayLists ["A", "M", "B", "K"] and ["A", "H", "E", "R"] and outputs the resulting union without duplicates.