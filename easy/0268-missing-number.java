// 268. Missing Number
// Difficulty: Easy
// https://leetcode.com/problems/missing-number/
// Runtime: 1 ms | Memory: 46.9 MB

class Solution {
    public int missingNumber(int[] nums) {
        int  i = 0;
        while(i < nums.length) {
            int correct = nums[i];
            if(nums[i] < nums.length && nums[i] != nums[correct]){
                swap(nums, i, correct);
            }else {
                i++;
            }
        }

        // search for elements
        for(int index = 0; index < nums.length; index++){
            if(nums[index] != index){
                return index;
            }
        }
        return nums.length;
    }

    static void swap(int[] nums, int i, int correct){
        int temp = nums[i];
        nums[i]= nums[correct];
        nums[correct] = temp;
    }
}
