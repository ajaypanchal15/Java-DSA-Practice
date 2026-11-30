package Recursionall;

public class probl1 {
    public static void printDecre(int n){ //function
        if(n == 1){
            System.out.println(n);
            return;
        }
        System.out.print(n+" ");
        printDecre(n-1);
    }
    public static void main(String[] args) {
        // problem 1
        // Print numbers from n to 1 (Decreasing Order)
        /*
        n = 10                          10   f(x)(print from n to 1)     = n+F(n-1) 10 9to1 ---9 8to1  
        10 9 8 7 6 5 4 3 2 1                                               9+f(8)
        for(int i = 10; i>=1; i--)
        print(i)
         */
        int n = 10;
        printDecre(n);


    }
    
}
/*
CALL STACK  >> 1 ke upper 1 rakhna stack kha jata hai 
|                   |
|                   |
|printDec n=9       |
|printDec n=10      |
|main N=10          |
---------------------
Decreasing Order */