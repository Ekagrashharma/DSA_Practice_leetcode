package arrays;

public class LargestElement{

    public static void main(String[] args) {
      int[] nums = {3, 5, 6, 7, 9, 6};

      System.out.println( findLargestElement(nums));
    }

    static int findLargestElement(int[] nums){
      int largest = nums[0];
      int n = nums.length;

      for(int i=0; i<n; i++){
        if(nums[i] > largest){
          largest = nums[i];
        }
      }
      return largest;
    }

}