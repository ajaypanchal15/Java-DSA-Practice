package Recursionall;
//Problem 2
// Print numbers from n to 1 (increasing Order)
//n=5
//12345
//f(n) = f(n-1) + n                 f(n) = n+f(n-1)
//       f(n-2) + (n-1)         

public class stackoverflw {
    //Recursion function
    public static void printIncreas(int n){
        if(n == 1){
            System.out.print(n+" ");
            return ;
        }
        printIncreas(n-1);
        System.out.print(n+" ");
    }
    public static void main(String[] args) {
        /*
        1) parameter mean ^high
        2) too many calls 
        stack full hone ko stack overflow bolte hai 
        BASE CASE htta diya to stack overflow ho jaye ga*/
        int n = 10;
        printIncreas(n);
    }
    
}

/*
CALL STACK
Increasing Order
|           |
|           |
|PI n=3     |
|PI n=4     |
|PI n=5     |
|main n=5   |
-------------
 */
