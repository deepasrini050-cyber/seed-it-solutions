/**
 * Problem: Q0.177 - Print First and Last Digits of a Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-25
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution her
      String n = sc.next();
      System.out.println(n.charAt(0) + " " + n.charAt(n.length()-1));
    }
}
