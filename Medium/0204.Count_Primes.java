// ┌──────────────────────────────────────────────────────┐
// │  #204   Count Primes
// │  Difficulty : Medium
// │  Language   : java
// │  URL        : https://leetcode.com/problems/count-primes/
// │  Synced by  : LeetSync Pro
// └──────────────────────────────────────────────────────┘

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

        for (int i = 2; i <= (n - 1) / i; i++) {

        prime[1] = false;
        prime[0] = false;

        Arrays.fill(prime, true);

        boolean[] prime = new boolean[n];