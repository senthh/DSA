package org.dsa;

// Leetcode 70 CLimbing Stairs

public class ClaimbingStairs {
  public int climbingStairs(int n) {
    if (n == 1) {
      return 1;
    }
    int first = 1;
    int second = 2;
    for (int i = 3; i <=n; i++) {
      int third = first + second;
      first = second;
      second = third;
    }
    return second;
  }
  public static void main(String args[]) {
    ClaimbingStairs cs = new ClaimbingStairs();
    System.out.println(cs.climbingStairs(5));
  }
}
