package logicalProgram;
// Java program raw logic  write a program convert array to arraylist
import java.util.ArrayList;
import java.util.Arrays;

public class ArrayToArrayList {
    public static void main(String[] args) {
        // Example array
        String[] array = {"Apple", "Banana", "Cherry"};

        // Convert array to ArrayList
        ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(array));

        // Print the ArrayList
        System.out.println("ArrayList: " + arrayList);
    }
}
