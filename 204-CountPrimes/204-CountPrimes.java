// Last updated: 12/4/2026, 9:14:31 PM
class Solution {
    public int countPrimes(int n) {
      
        if (n <= 2) return 0;

        boolean[] prime = new boolean[n];

        Arrays.fill(prime, true);

        prime[0] = false;
        prime[1] = false;

        for (int i = 2; i <= (n - 1) / i; i++) {

            if (prime[i]) {

                for (int j = i * i; j < n; j += i) {
                    prime[j] = false;
                }
            }
        }

        int count = 0;

        for (int i = 2; i < n; i++) {
            if (prime[i]) {
                count++;
            }
        }

        return count;
    } 
}