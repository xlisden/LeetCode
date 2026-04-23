package com.day.easy;

import java.util.Arrays;

public class Can_Place_Flowers_605 {

    public static void main(String[] args) {

        int[] fb1 = {0, 1, 0, 0, 1, 0, 0};
        int n1 = 3;

        int[] fb2 = {1, 1, 0, 1, 0, 0};
        int n2 = 3;

        int[] fb3 = {1, 1, 1, 0, 0, 0, 1};
        int n3 = 3;

        int[] fb4 = {0, 0, 1, 0, 0, 1, 0, 0};
        int n4 = 3;

        System.out.println(Arrays.toString(fb1) + ": " + canPlaceFlowers(fb1.clone(), n1));
        System.out.println(Arrays.toString(fb2) + ": " + canPlaceFlowers(fb2.clone(), n2));
        System.out.println(Arrays.toString(fb3) + ": " + canPlaceFlowers(fb3.clone(), n3));
        System.out.println(Arrays.toString(fb4) + ": " + canPlaceFlowers(fb4.clone(), n4));

        int[] flowerbed1 = {1, 0, 0, 0, 1};
        int nn1 = 1;
        System.out.println("{1, 0, 0, 0, 1}: " + canPlaceFlowers(flowerbed1, nn1)); // true
        int[] flowerbed2 = {1, 0, 0, 0, 1};
        int nn2 = 2;
        System.out.println("{1, 0, 0, 0, 1}: " + canPlaceFlowers(flowerbed2, nn2)); //false
    }

    public static boolean canPlaceFlowers(int[] flowerbed, int n) {
        if (n == 0) return true;
        for (int i = 0; i < flowerbed.length; i++) {
            boolean izq = (i == 0) || (flowerbed[i - 1] == 0);
            boolean der = (i == flowerbed.length - 1) || (flowerbed[i + 1] == 0);

            if (izq && der && flowerbed[i] == 0) {
                n--;
                flowerbed[i] = 1;
            }
        }
        return n <= 0;
    }
}