// ┌──────────────────────────────────────────────────────┐
// │  #125   Valid Palindrome
// │  Difficulty : Easy
// │  Language   : java
// │  URL        : https://leetcode.com/problems/valid-palindrome/
// │  Synced by  : LeetSync Pro
// └──────────────────────────────────────────────────────┘

class Solution {
    public boolean isPalindrome(String s) {
       s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        return check(s , 0);
    }

    static boolean check (String s , int i ){

        
        if(i >= s.length() -1) return true ;
        if(s.charAt(i) != s.charAt(s.length() - i -1)){
            return false ;
        }
        return check ( s , i+1);
    }
}