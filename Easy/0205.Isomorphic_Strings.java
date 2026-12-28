// ┌──────────────────────────────────────────────────────┐
// │  #205   Isomorphic Strings
// │  Difficulty : Easy
// │  Language   : java
// │  URL        : https://leetcode.com/problems/isomorphic-strings/
// │  Synced by  : LeetSync Pro
// └──────────────────────────────────────────────────────┘

HashMap<Character, Integer> map = new HashMap<>();
        HashMap<Character, Integer> reverseMap = new HashMap<>();

        for(int i=0; i < s.length(); ++i){
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            if(!map.containsKey(c1)){
                map.put(c1, i);
            }
            if(!reverseMap.containsKey(c2)){
                reverseMap.put(c2, i);
            }
// !m1.get(s1.charAt(i)).equals(m2.get(s2.charAt(i)))
            if(!map.get(c1).equals(reverseMap.get(c2))){
                return false;
            }
        }
    public boolean isIsomorphic(String s, String t) {
class Solution {