package Collectionjavacode;
// java program raw logic  with collection framework
// write a code how do reverse word given sentence without using any predefined method input - harshal
public class SentenceReverser {
    public static void main(String[] args) {
        String sentence = "harsh";
        String reversedSentence = reverseSentence(sentence);
        System.out.println("Reversed sentence: " + reversedSentence);
    }

    private static String reverseSentence(String sentence) {
        // Create a StringBuilder to store the reversed sentence
        StringBuilder reversedSentence = new StringBuilder();

        // Create a StringBuilder to store each word
        StringBuilder wordBuilder = new StringBuilder();

        // Iterate through each character in the sentence
        for (int i = 0; i < sentence.length(); i++) {
            char c = sentence.charAt(i);

            // Check if the character is a whitespace or the last character in the sentence
            if (Character.isWhitespace(c) || i == sentence.length() - 1) {
                // If it is a whitespace or the last character, reverse and append the word to the reversed sentence
                if (i == sentence.length() - 1) {
                    wordBuilder.append(c);
                }
                String reversedWord = reverseWord(wordBuilder.toString());
                reversedSentence.append(reversedWord);

                // If it is a whitespace, append it as is to the reversed sentence
                if (Character.isWhitespace(c)) {
                    reversedSentence.append(c);
                }

                // Clear the wordBuilder to store the next word
                wordBuilder.setLength(0);
            } else {
                // If it is not a whitespace, append the character to the wordBuilder
                wordBuilder.append(c);
            }
        }

        return reversedSentence.toString();
    }

    private static String reverseWord(String word) {
        // Create a StringBuilder to store the reversed word
        StringBuilder reversedWord = new StringBuilder();

        // Iterate through each character in the word in reverse order
        for (int i = word.length() - 1; i >= 0; i--) {
            char c = word.charAt(i);
            // Append the character to the reversed word
            reversedWord.append(c);
        }

        return reversedWord.toString();
    }

}
