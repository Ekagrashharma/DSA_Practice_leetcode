package recursion ;

public class Palindrome {

    public static void main(String[] args) {
        rec(8);
    }

    static void rec( int n ){
        if(n == 0){
            return;
        }
        System.out.println(n);
        rec( n-1);
    }
}