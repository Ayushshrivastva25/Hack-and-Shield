package com.hackandshield.beta;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class WordScramble {

    // List of words to guess
    private static final List<String> WORDS = new ArrayList<>();

    static {
        // Initialize the list with words
        Collections.addAll(WORDS, "programming", "java", "android", "development",
                "debugging", "variable", "interface", "inheritance",
                "polymorphism", "scramble","phising","malware","DDos","threats","firewall","antivirus","security","stegnoghaphy","encryption","virus","trojan","worm",
        "defender","scan","services","password","breach","alter","hacked");
    }

    public static String[] getScrambledWord() {
        // Randomly select a word
        String originalWord = WORDS.get(new Random().nextInt(WORDS.size()));

        // Scramble the word
        String scrambledWord = scrambleWord(originalWord);

        // Return both scrambled and original words
        return new String[]{scrambledWord, originalWord};
    }


    private static String scrambleWord(String word) {
        // Convert the word into an array of characters
        List<Character> chars = new ArrayList<>();
        for (char c : word.toCharArray()) {
            chars.add(c);
        }

        // Shuffle the characters
        Collections.shuffle(chars);

        // Convert the shuffled characters back into a string
        StringBuilder scrambledWord = new StringBuilder();
        for (char ch : chars) {
            scrambledWord.append(ch);
        }

        // Ensure the scrambled word is different from the original word
        if (scrambledWord.toString().equals(word)) {
            return scrambleWord(word); // Rescramble if it matches the original word
        }

        return scrambledWord.toString();
    }
    
    public static boolean checkAnswer(String userAnswer, String correctWord) {
        return userAnswer.equalsIgnoreCase(correctWord);
    }
}
