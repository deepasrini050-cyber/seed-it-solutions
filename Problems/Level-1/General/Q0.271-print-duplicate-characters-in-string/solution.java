/**
 * Problem: Q0.271 - Print Duplicate Characters in String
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
      String s=sc.nextLine().toLowerCase();
      int[]count=new int[256];
      for(int i=0;i<s.length();i++)
        {
          char c=s.charAt(i);
          if(c!=' ')count[c]++;
        }
      StringBuilder sb=new StringBuilder();
      for(int i=0;i<s.length();i++){
        char c = s.charAt(i);
      if(c!=' ' && count[c]>1){
       if(sb.length()>0)sb.append(" ");
        sb.append(c);
        count[c]=0;
      }
      
      }
    System.out.println(sb.toString());
    }
}
