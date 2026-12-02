// Last updated: 12/2/2026, 2:23:20 PM
class Solution {
    public boolean isPalindrome(int x) {
        int rev = 0 ;
        int dup = x;
        if (x < 0) {
        return false;
        }
        while ( x != 0 ){
                int ld = x % 10 ;
                x = x/10;
                rev = rev * 10 + ld;
            }
        if(rev == dup ) return true ; 
        else return false ; 
    }

}