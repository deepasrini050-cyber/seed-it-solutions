/**
 * Problem: Q0.268 - Swap First and Last Words in Sentence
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
        // Write your solution here
      String s = sc.nextLine();
      String[] a = s.split(" ");

      String temp = a[0];
      a[0] = a[a.length-1];
      a[a.length-1] = temp;
      System.out.println(String.join(" ",a));
      
    }
}
