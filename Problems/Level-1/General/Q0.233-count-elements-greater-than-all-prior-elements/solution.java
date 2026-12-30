/**
 * Problem: Q0.233 - Count Elements Greater Than All Prior Elements
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      int count=0,max =Integer.MIN_VALUE;

      for(int i =0;i<n;i++){
        int x=sc.nextInt();
        if(x>max){
          count++;
          max=x;
          
        }
      
      }
      System.out.println(count);
    }
  
}
