// ┌──────────────────────────────────────────────────────┐
// │  #204   Count Primes
// │  Difficulty : Medium
// │  Language   : java
// │  URL        : https://leetcode.com/problems/count-primes/
// │  Synced by  : LeetSync Pro
// └──────────────────────────────────────────────────────┘

Arrays.fill(prime, true);

        prime[0] = false;
        prime[1] = false;

        for (int i = 2; i <= (n - 1) / i; i++) {

            if (prime[i]) {

                for (int j = i * i; j < n; j += i) {
                    prime[j] = false;
                }
            }
        }

        int count = 0;

        for (int i = 2; i < n; i++) {
            if (prime[i]) {
                count++;
            }
        }

        return count;
    }