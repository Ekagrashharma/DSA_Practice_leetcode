// ┌──────────────────────────────────────────────────────┐
// │  #14    Longest Common Prefix
// │  Difficulty : Easy
// │  Language   : java
// │  URL        : https://leetcode.com/problems/longest-common-prefix/
// │  Synced by  : LeetSync Pro
// └──────────────────────────────────────────────────────┘

class Solution {
    public String longestCommonPrefix(String[] strs) {
        String prefix = strs[0];

        for(String word : strs){
            while(!word.startsWith(prefix)){
                prefix = prefix.substring(0, prefix.length()-1);

                if(prefix.isEmpty()) return "";
            }
        }
    return prefix;
    }
}