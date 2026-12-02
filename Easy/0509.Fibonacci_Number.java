// ┌──────────────────────────────────────────────────────┐
// │  #509   Fibonacci Number
// │  Difficulty : Easy
// │  Language   : java
// │  URL        : https://leetcode.com/problems/fibonacci-number/
// │  Synced by  : LeetSync Pro
// └──────────────────────────────────────────────────────┘

class Solution {
    public int fib(int n) {
        return f(n);    
    }

    static int f( int n ){
        if( n <= 1){
            return n;
        }
        int first = f(n-1);
        int last = f(n-2);
        return first + last;
    }

}