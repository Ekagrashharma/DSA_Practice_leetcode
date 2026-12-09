// ┌──────────────────────────────────────────────────────┐
// │  #507   Perfect Number
// │  Difficulty : Easy
// │  Language   : java
// │  URL        : https://leetcode.com/problems/perfect-number/
// │  Synced by  : LeetSync Pro
// └──────────────────────────────────────────────────────┘

class Solution {
    public boolean checkPerfectNumber(int num) {
        int div = 0 ;
        for(int i = 1; i <= num/2; i++){
            if(num % i == 0){
                div = div + i;
            }
        }
        if(div != num ){
            return false;
        }
        return true;
    }
}