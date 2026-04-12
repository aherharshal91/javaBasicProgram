package logicalProgram;
// Java program raw logic write a program traverse or iterate arraylist using enhance for loop and iterator
import java.util.ArrayList;

public class EnhancedForLoopExample {

    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");

        // Using enhanced for loop
        for (String fruit : list) {
            System.out.println(fruit);
        }
    }
}
