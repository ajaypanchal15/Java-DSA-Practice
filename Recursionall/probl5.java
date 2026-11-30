package Recursionall;
//problem 5
// Print Nth fibonacci number.
//0 1 1 2 3 5 8 13 21.......
//0 1 2 3 4 5 6  7 8...nth fibonacci number
//fib~n+2 = fib~n+fib~n+1            ~means n niche aaye ga
//fib~n= fib~n-1+fib~n-2

//fib~5= fib~4+fib3--->fib~3+fib~2--->fib~2+fib~1--->fib~1+fib~0


/*
fib(int n)
if {n=0->0
    n=1->1}BASE CASE
fib~N-1= fib(n-1)
fib~N-2= fib(n-2)
fib~N-3= fib(n-3)
return fib~N

*/
public class probl5 {
    //caluclate nth term in fibonacci
    public static int fibonacci(int n){
        if(n == 0 || n == 1){  //BASE CASE
            return n;
        }
        int fnml = fibonacci(n-1);  // 1
        int fnm2 = fibonacci(n-2);  // 2
        int fn =fnml + fnm2;
        return fn;
    }


    public static void main(String[] args) {
        int n = 15;
        System.out.println(fibonacci(n));
        
    }
    
}
/*
FIBONACCI CODE
public static int fib(int n){
if(n == 0 || n ==1){
return n;
}
int f1 = int fib(n-1);
int f2 = int fib(n-2);
return f1 + f2;
}
*/
//STACK ANALYSIS