package hashing;

import java.util.HashMap;

public class SecondFrequent {
  public static void main(String[] args) {
    int[] nums = {1, 2, 2, 3, 3, 3};

    System.out.println(SecondMostFrequent(nums));
  }

  static  int SecondMostFrequent(int[] nums) {
    HashMap<Integer, Integer> map = new HashMap<>();

    // traverse the array
    for (int num : nums) {
      map.put(num, map.getOrDefault(num, 0) + 1);
    }

    int maxFreq = 0;
    int secMaxFreq = 0;

    for (int freq : map.values()) {
      if (freq > maxFreq) {

        secMaxFreq = maxFreq;

        maxFreq = freq;
      } else if (freq > secMaxFreq && freq < maxFreq) {
        secMaxFreq = freq;
      }
    }

    if (secMaxFreq == 0) {
      return -1;
    }

    // find smallest in the second frequecncy

    int ans = Integer.MAX_VALUE;
    for (int key : map.keySet()) {
      if (map.get(key) == secMaxFreq) {
        ans = Math.min(ans, key);
      }
    }

    return ans;
  }

}