package hashing;

public class FindMaximumOccuring {

    public static void main(String[] args) {

        int[] arr = {4, 4, 5, 5, 6};

        System.out.println(mostFrequentElement(arr));
    }

    static int mostFrequentElement(int[] nums) {

        int[] hash = new int[10001];

        // Count frequency
        for (int i = 0; i < nums.length; i++) {
            hash[nums[i]]++;
        }

        int max = 0;
        int ans = Integer.MAX_VALUE;

        // Find most frequent element
        for (int i = 0; i < hash.length; i++) {

            if (hash[i] > max) {
                max = hash[i];
                ans = i;
            }
            else if (hash[i] == max && hash[i] > 0) {
                ans = Math.min(ans, i);
            }
        }

        return ans;
    }
}
