// ┌──────────────────────────────────────────────────────┐
// │  #1903  Largest Odd Number in String
// │  Difficulty : Easy
// │  Language   : java
// │  URL        : https://leetcode.com/problems/largest-odd-number-in-string/
// │  Synced by  : LeetSync Pro
// └──────────────────────────────────────────────────────┘

class Solution {
    public String largestOddNumber(String num) {
        num = num.replaceFirst("^0+", "");
        int right = num.length()-1 ; 

        while( right >= 0 ){
            if((num.charAt(right)- '0') % 2 != 0){
        }
                return num.substring(0 , right +1 );
            }
    }
            right--;
        return "";
}