package Recursionall;

public class probl3 {
    //Print factorial of a number n.
    /*n! = n*(n-1)!  -> f(n)= n*f(n-1)
    */

    public static int  fact(int n){
        if(n == 0){
            return 1; //ye yha hmne base case daal diya
        }
        int fnm1 = fact(n-1);
        int fn = n * fact(n-1);
        return fn;
    }
    public static void main(String[] args) {
        int n = 5;
        System.out.println(fact(n));
       
    }
}
/*
STACK ANALYSIS
|          |                n==0 =>return 1
|          |                fn-1
|fact n=3  |                fn =n*fn-1
|fact n=4  |                return fn
|fact n=5  |
|main n=5  |
------------
 */
