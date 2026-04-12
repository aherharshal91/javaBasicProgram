package Collectionjavacode;

// java program raw logic  with collection framework
// write a code how the count occurrence of given character string  input - globant india pune  character - i
public class CharacterOccurrenceCounter {
    public static void main(String[] args) {
        String input = "globant india pune";
        char targetChar = 'i';
        int occurrenceCount = countCharacterOccurrence(input, targetChar);
        System.out.println("Occurrence count of character '" + targetChar + "': " + occurrenceCount);
    }

    private static int countCharacterOccurrence(String input, char targetChar) {
        int occurrenceCount = 0;

        // Convert the input string to lowercase
        String lowercaseInput = input.toLowerCase();

        // Iterate through each character in the string
        for (char c : lowercaseInput.toCharArray()) {
            // Check if the character matches the target character
            if (c == targetChar) {
                occurrenceCount++;
            }
        }

        return occurrenceCount;
    }

}

//  In this program, we iterate through each character in the input string and check
//  if it matches the target character. If there's a match, we increment the occurrence count.
//  Finally, we print the occurrence count of the target character.
//  In this case, the output will be "Occurrence count of character 'i': 3" since the character 'i' appears 3 times in the string "globant india pune".
