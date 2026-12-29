/**
 * Problem: Q0.278 - Reverse Odd Length Words in Sentence
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-29
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      if(!sc.hasNextLine())return;
      String[] words = sc.nextLine().split(" ");
      StringBuilder out = new StringBuilder();
      for(int i=0;i<words.length;i++){
        String w = words[i];
      if(w.length()%2!=0){
        out.append(new StringBuilder(w).reverse());
        
      }else{
        out.append(w);
        
      }
      if(i<words.length-1)out.append(" ");
    }
  System.out.println(out.toString());
}
}
