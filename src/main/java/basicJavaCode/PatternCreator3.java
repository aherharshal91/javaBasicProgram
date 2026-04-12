package basicJavaCode;

import java.util.ArrayList;
import java.util.List;

// java program raw logic  with collection framework write a code create below pattern
//888888
//  8888
//    88
//     8
public class PatternCreator3 {
    public static void main(String[] args) {
        int rows = 4;
        createPattern(rows);
    }

    private static void createPattern(int rows) {
        int num = 8;
        int spaces = 0;

        for (int i = rows; i >= 1; i--) {
            // Create a list to store the characters for the current row
            List<String> characters = new ArrayList<>();

            // Add the required number of spaces for the current row
            for (int j = 1; j <= spaces; j++) {
                characters.add(" ");
            }

            // Add the required number of numbers for the current row
            for (int j = 1; j <= i; j++) {
                characters.add(String.valueOf(num));
            }

            // Join the characters and print the row
            String pattern = String.join("", characters);
            System.out.println(pattern);

            // Increase the number of spaces for the next row
            spaces++;
        }
    }

}
