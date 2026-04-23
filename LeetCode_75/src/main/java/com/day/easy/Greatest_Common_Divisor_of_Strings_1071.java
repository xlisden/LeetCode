package com.day.easy;

public class Greatest_Common_Divisor_of_Strings_1071 {
    public static void main(String[] args) {
        System.out.println("str1 = \"ABCABC\", str2 = \"ABC\"");
        System.out.println(gcdOfStrings("ABCABC", "ABC"));

        System.out.println("str1 = \"ABABAB\", str2 = \"ABAB\"");
        System.out.println(gcdOfStrings("ABABAB", "ABAB"));

        System.out.println("str1 = \"LEET\", str2 = \"CODE\"");
        System.out.println(gcdOfStrings("LEET", "CODE"));

        System.out.println("str1 = \"AAAAAB\", str2 = \"AAA\"");
        System.out.println(gcdOfStrings("AAAAAB", "AAA"));
    }

    public static String gcdOfStrings(String str1, String str2) {
        if (!str1.concat(str2).equals(str2.concat(str1))) {
            return "";
        } else {
            return str1.substring(0, getGratestCommonDivisor(str1.length(), str2.length()));
        }
    }

    public static Integer getGratestCommonDivisor(int len1, int len2) {
        while (len2 > 0) {
            int residuo = len1 % len2;
            len1 = len2;
            len2 = residuo;
        }
        return len1;
    }

}
/*
    public static String gcdOfStrings(String str1, String str2) {
        String firstDivider = str1.substring(0, str2.length());
        String secondDivider = str1.substring(firstDivider.length(), str1.length());

        if (firstDivider.equals(str2)) {
            if (secondDivider.equals(str2)) {
                return secondDivider;
            }

            String thirdDivider = str2.substring(0, secondDivider.length());

            if (thirdDivider.equals(secondDivider)) {
                return secondDivider;
            }
        }

        return "";
    }
*/
/*
    public static Integer getGratestCommonDivisor(int len1, int len2) {
        int gcd = 1;
        for (int i = 2; i <= Integer.min(len1, len2); i++) {
            if (len1 % i == 0 && len2 % i == 0) {
                gcd = i;
            }
        }
        return gcd;
    }
*/