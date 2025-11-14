package org.example;

import java.util.List;

public class Main {

    private static void printResults(String text, String pattern, List<Integer> matches) {
        System.out.println("Text: \"" + text + "\"");
        System.out.println("Pattern: \"" + pattern + "\"");
        System.out.println("Length of the text: " + text.length());
        System.out.println("Length of the pattern: " + pattern.length());

        if (matches.isEmpty()) {
            System.out.println("No matches found");
        } else {
            System.out.println("Matches found: " + matches.size());
            System.out.println("Positions: " + matches);
        }
        System.out.println("---");
    }

    public static void main(String[] args) {

        System.out.println("test 1: Small string");
        String text1 = "hello world";
        String pattern1 = "world";
        List<Integer> matches1 = RabinKarp.search(text1, pattern1);
        printResults(text1, pattern1, matches1);

        System.out.println("test 2: Middle string with repeat");
        String text2 = "ababcabcabababc";
        String pattern2 = "abc";
        List<Integer> matches2 = RabinKarp.search(text2, pattern2);
        printResults(text2, pattern2, matches2);

        System.out.println("test 3: Long string");
        String text3 = "a" + "b".repeat(98) + "a";
        String pattern3 = "ba";
        List<Integer> matches3 = RabinKarp.search(text3, pattern3);
        printResults(text3, pattern3, matches3);
    }
}