package arrays;

public class MaximumFrequency {
     public static void main(String[] args) {

        int[] arr = {1, 2, 2, 3, 3, 3};

        int[] frequency = new int[10001];

        for (int num : arr) {
            frequency[num]++;
        }

        int maxFrequency = 0;
        int result = Integer.MAX_VALUE;

        for (int i = 0; i < frequency.length; i++) {

            if (frequency[i] > maxFrequency) {
                maxFrequency = frequency[i];
                result = i;
            }
        }

        System.out.println("Most frequent element: " + result);
        System.out.println("Frequency: " + maxFrequency);
      }
}
