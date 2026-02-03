package org.dsa;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

// 1. Two Sum
public class TwoSum {
  public int[] twoSum(int[] nums, int target) {
    Map<Integer, Integer> indices_map = new HashMap<Integer, Integer>();

    for(int i = 0; i < nums.length; i++) {
      int num = target - nums[i];
      if (indices_map.containsKey(num)) {
        return new int[] {indices_map.get(num), i};
      }
      indices_map.put(nums[i], i);
    }
    return null;

  }
  public static void main(String[] args) {
    int[] nums = {2,7,11,15};
    TwoSum ts = new TwoSum();
    System.out.println(Arrays.toString(ts.twoSum(nums, 9)));

  }
}
