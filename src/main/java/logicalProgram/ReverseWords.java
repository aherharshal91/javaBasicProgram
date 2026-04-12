package logicalProgram;

public class ReverseWords {
    public static void main(String[] args) {
        String sentence = "harshal";
        String reversedSentence = reverseWords(sentence);
        System.out.println(reversedSentence);
    }

    public static String reverseWords(String sentence) {
        // Split the sentence into words
        String[] words = splitSentence(sentence);

        // Reverse the order of words
        StringBuilder reversed = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);
            if (i != 0) {
                reversed.append(" ");
            }
        }

        return reversed.toString();
    }

    public static String[] splitSentence(String sentence) {
        // Count the number of words
        int wordCount = 1;
        for (int i = 0; i < sentence.length(); i++) {
            if (sentence.charAt(i) == ' ') {
                wordCount++;
            }
        }

        // Create an array to hold the words
        String[] words = new String[wordCount];
        int wordIndex = 0;
        StringBuilder word = new StringBuilder();

        // Extract words from the sentence
        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);
            if (ch == ' ') {
                words[wordIndex++] = word.toString();
                word = new StringBuilder();
            } else {
                word.append(ch);
            }
        }
        words[wordIndex] = word.toString();

        return words;
    }
}
