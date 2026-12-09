// ┌──────────────────────────────────────────────────────┐
// │  #204   Count Primes
// │  Difficulty : Medium
// │  Language   : java
// │  URL        : https://leetcode.com/problems/count-primes/
// │  Synced by  : LeetSync Pro
// └──────────────────────────────────────────────────────┘

class Solution {
    public int countPrimes(int n) {
        int count = 0;
        for(int i=2; i*i <= n; i++){
            if(n % i == 0){
                count++;
            }
        } 
            if(n/i != i){
                count++;
            }
        if(count == 2){
    return 0;
    }
            return n;
        }

        if( n == 0 || n==1 ) return 0 ;
}