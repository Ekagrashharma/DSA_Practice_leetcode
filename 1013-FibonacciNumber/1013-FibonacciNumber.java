// Last updated: 12/2/2026, 2:23:05 PM
class Solution {
    public int fib(int n) {
        return f(n);    
    }

    static int f( int n ){
        if( n <= 1){
            return n;
        }
        int first = f(n-1);
        int last = f(n-2);
        return first + last;
    }

}