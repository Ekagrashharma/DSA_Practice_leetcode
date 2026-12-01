// ┌──────────────────────────────────────────────────────┐
// │  #344   Reverse String
// │  Difficulty : Easy
// │  Language   : java
// │  URL        : https://leetcode.com/problems/reverse-string/
// │  Synced by  : LeetSync Pro
// └──────────────────────────────────────────────────────┘

class Solution {
    public void reverseString(char[] s) {
        reverse(s , s.length -1 , 0);
    }

    static void reverse(char[] s,int right,int left){
        // base condition 
            if(left >= right){
                return ;
            }

        // swap 
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            reverse(s , right - 1, left + 1);
    }
}