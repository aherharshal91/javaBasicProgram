package logicalProgram;
// java program raw logic write a code how the count occurrence of given character string  input - globant india pune  character - i
public class CharacterCount {

    public static void main(String[] args) {
        String input = "globant india pune";
        char characterToCount = 'i';
        int count = 0;

        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == characterToCount) {
                count++;
            }
        }

        System.out.println("The character '" + characterToCount + "' appears " + count + " times in the string.");
    }
}
