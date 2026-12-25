/**
 * Problem: Q0.269 - Most Frequent Character in String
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
      String s = sc.nextLine();
    int[] f = new int[256];
      for (char c : s.toCharArray()) 
        if(c !=' ') f[c]++;
        int max = 0;  
      char res = 0;
      for (char c :s.toCharArray()){
        if(c !=' '&& f[c]>max)
        {
          max=f[c];
          res = c; 
        }
      }
      System.out.println(res + ":" +max);
        
}
}
