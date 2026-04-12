package basicJavaCode;

import java.util.ArrayList;
import java.util.List;

// java program raw logic  with collection framework write a code create below pattern
//*****
//****
//***
//**
//*
public class PatternCreator2 {
    public static void main(String[] args) {
        int rows = 5;
        createPattern(rows);
    }

    private static void createPattern(int rows) {
        for (int i = rows; i >= 1; i--) {
            // Create a list to store the asterisks for the current row
            List<String> asterisks = new ArrayList<>();

            // Add the required number of asterisks for the current row
            for (int j = 1; j <= i; j++) {
                asterisks.add("*");
            }

            // Join the asterisks and print the row
            String pattern = String.join("", asterisks);
            System.out.println(pattern);
        }
    }

}
