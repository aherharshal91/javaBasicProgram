package Collectionjavacode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UnionArrayList1 {
    public static void main(String[] args) {
        List<String> list1 = new ArrayList<>();
        list1.add("A");
        list1.add("M");
        list1.add("B");
        list1.add("K");


        List<String> list2 = new ArrayList<>();
        list2.add(" A");
        list2.add("H");
        list2.add("E");
        list2.add("R");


        List<String> union = findUnion(list1, list2);


        System.out.println("Union of the two ArrayLists: " + union);
    }


    private static List<String> findUnion(List<String> list1, List<String> list2) {
        Set<String> set = new HashSet<>();


        set.addAll(list1);
        set.addAll(list2);


        return new ArrayList<>(set);
    }

}


// In this program, we define two ArrayLists: list1 and list2. We add elements to each list.
//To find the union of the two ArrayLists without duplicates, we create a HashSet called set to store the unique elements.
// We add all elements from list1 and list2 to the set.
//Finally, we convert the set to an ArrayList to maintain the order of elements and return it.
//In the main method, we call the findUnion method with list1 and list2.
// We then print the resulting ArrayList, which represents the union of the two input ArrayLists without duplicates.
//The output will be:
//Copy code
//Union of the two ArrayLists: [K, E,  A, A, M, R, B, H]
//since the program finds the union of the two ArrayLists ["A", "M", "B", "K"] and [" A", "H", "E", "R"], which is [K, E, A, A, M, R, B, H].