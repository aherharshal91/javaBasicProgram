package logicalProgram;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UnionOfArrayLists {
    public static void main(String[] args) {
        // Input lists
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

        // Find union without duplicates
        List<String> unionList = unionWithoutDuplicates(list1, list2);

        // Print the result
        System.out.println("Union of the two lists without duplicates: " + unionList);
    }

    public static List<String> unionWithoutDuplicates(List<String> list1, List<String> list2) {
        // Use a Set to store elements and automatically handle duplicates
        Set<String> set = new HashSet<>(list1);
        set.addAll(list2);

        // Convert the set back to a list
        return new ArrayList<>(set);
    }
}
