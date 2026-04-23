package com.day.easy;

import java.util.ArrayList;
import java.util.List;

public class Kids_With_the_Greatest_Number_of_Candies_1431 {
    public static void main(String[] args) {
        System.out.println("{2, 3, 5, 1, 3}");
        int[] candies1 = {2, 3, 5, 1, 3};
        int extra1 = 3;
        List<Boolean> result1 = kidsWithCandies(candies1, extra1);
        System.out.println("Example 1: " + result1);

        System.out.println("{4, 2, 1, 1, 2}");
        int[] candies2 = {4, 2, 1, 1, 2};
        int extra2 = 1;
        List<Boolean> result2 = kidsWithCandies(candies2, extra2);
        System.out.println("Example 2: " + result2);

        System.out.println("{12, 1, 12}");
        int[] candies3 = {12, 1, 12};
        int extra3 = 10;
        List<Boolean> result3 = kidsWithCandies(candies3, extra3);
        System.out.println("Example 3: " + result3);
    }

    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> resultado = new ArrayList<>(candies.length);
        int mayor = 0;
        for (int candy : candies) {
            if (candy > mayor) {
                mayor = candy;
            }
        }
        for (int i = 0; i < candies.length; i++) {
            resultado.add(candies[i] + extraCandies >= mayor);
        }
        return resultado;
    }
}
/*
    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> lista = new ArrayList<>();
        int mayor = 0;
        for (int i = 0; i < candies.length; i++) {
            mayor = (candies[i] >= mayor) ? candies[i] : mayor;
        }
        for (int i = 0; i < candies.length; i++) {
            lista.add((candies[i] + extraCandies >= mayor));
        }
        return lista;
    }
 */