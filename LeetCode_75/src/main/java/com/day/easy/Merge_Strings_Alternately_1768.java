package com.day.easy;

public class Merge_Strings_Alternately_1768 {

    public static void main(String[] args) {
        System.out.println("ab, pqrs");
        System.out.println(mergeAlternately("ab", "pqrs"));
        System.out.println("--------------------------------");
        System.out.println("abcd, pq");
        System.out.println(mergeAlternately("abcd", "pq"));
    }

    public static String mergeAlternately(String word1, String word2) {
        StringBuilder result = new StringBuilder();
        int w1 = word1.length();
        int w2 = word2.length();
        int i = 0;

        while (i < w1 || i < w2) {
            if (i < w1) {
                result.append(word1.charAt(i));
            }
            if (i < w2) {
                result.append(word2.charAt(i));
            }
            i++;
        }
        return result.toString();
    }

}
