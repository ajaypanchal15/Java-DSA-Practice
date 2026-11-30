package Recursionall;
//problem 4
//Print sum of first n natural numbers.
/*
n=5
f(n) = n+f(n-1)  ,f(5)--> 5+f(n)--> 4+f(3)--> 3+f(2)-->2+f(1)
*/
public class probl4 {
    public static int calculateSum(int n){
        if(n == 1){
            return 1;
        }
        int Sum1 = calculateSum(n-1);
        int Sn = n + Sum1;
        return Sn;
    }


    public static void main(String[] args) {
        int n=5;
        System.out.println(calculateSum(n));
    }
    
}
