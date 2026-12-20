package hashing;

public class FindsecondMostFrequentElement {

  public static void main(String[] args) {
    int[] nums = {1,2,2,3,3,3};

    System.out.println(secondMostFrequentElement(nums));
  }

  static int secondMostFrequentElement(int[] nums){
    int hash[] = new int[10001];
    int ans = Integer.MAX_VALUE;
    int max =0;
    int max2=0;

      for(int i=0; i < nums.length; i++ ){
          hash[nums[i]]++;
      }

      for(int i=0; i < hash.length; i++){
        if(hash[i] > max ){
          max = hash[i];
          ans = Math.min(max, max2 );
        
        }else if(hash[i] == max2 && hash[i] > 0){
          ans = Math.min(max2, i);
        }

      }
      return ans;
    }
}
