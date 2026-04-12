package Collectionjavacode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DuplicateRemover3 {

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(6);
        numbers.add(2);
        numbers.add(1);
        numbers.add(3);
        numbers.add(0);
        numbers.add(6);
        numbers.add(4);


        removeDuplicates(numbers);


        System.out.println("Unique numbers: " + numbers);
    }


    private static void removeDuplicates(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        numbers.clear();
        numbers.addAll(uniqueNumbers);
    }

}
