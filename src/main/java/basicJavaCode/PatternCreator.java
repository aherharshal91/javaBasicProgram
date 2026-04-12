package basicJavaCode;
// java program raw logic  with collection framework write a code create below pattern
//1****
//*2***
//**3**
//***4*
//****5
import java.util.ArrayList;
import java.util.List;

public class PatternCreator {
    public static void main(String[] args) {
        int rows = 5;
        createPattern(rows);
    }

    private static void createPattern(int rows) {
        for (int i = 1; i <= rows; i++) {
            // Create a list to store the characters for the current row
            List<String> characters = new ArrayList<>();

            // Add the required number of asterisks for the current row
            for (int j = 1; j <= i - 1; j++) {
                characters.add("*");
            }

            // Add the number for the current row
            characters.add(String.valueOf(i));

            // Add the required number of asterisks for the remaining part of the row
            for (int j = i + 1; j <= rows; j++) {
                characters.add("*");
            }

            // Join the characters and print the row
            String pattern = String.join("", characters);
            System.out.println(pattern);
        }
    }

}
