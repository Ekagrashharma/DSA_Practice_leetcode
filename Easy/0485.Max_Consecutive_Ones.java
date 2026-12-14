// ┌──────────────────────────────────────────────────────┐
// │  #485   Max Consecutive Ones
// │  Difficulty : Easy
// │  Language   : java
// │  URL        : https://leetcode.com/problems/max-consecutive-ones/
// │  Synced by  : LeetSync Pro
// └──────────────────────────────────────────────────────┘

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
         int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                count++;
            } else {
                maxCount = Math.max(count, maxCount);
                count = 0;
            }
        }

        int maxCount = 0;
    }

        return maxCount;
}