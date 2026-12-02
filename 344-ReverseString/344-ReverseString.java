// Last updated: 12/2/2026, 2:23:09 PM
class Solution {
    public void reverseString(char[] s) {
        reverse(s , s.length -1 , 0);
    }

    static void reverse(char[] s,int right,int left){
        // base condition 
            if(left >= right){
                return ;
            }

        // swap 
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            reverse(s , right - 1, left + 1);
    }
}