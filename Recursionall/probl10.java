package Recursionall;
//problem 10
//Print x^n in O(logn)

/*
c1: x^n 2(^10) = x^n/2 * x^n/2
n =even (2^5)*(2^5) = 2^5+5 =2^10


c2: x^n(2^5) = x*x^n/2 * x^n/2
n=odd          (2) * (2^2) * (2^2) = 2^1+2+2 = 2^5
*/
public class probl10 {

    public static int optimizedPower(int a, int n){
        if(n == 0){ //BASE CASE
            return 1;
        }
        // int halfPowerSq = optimizedPower(a, n/2) * optimizedPower(a, n/2);  //double call kiya tha yha
        int halfPower = optimizedPower(a, n/2);  //single call lgg rhi hai yha
        int halfPowerSq = halfPower * halfPower;
        //n is odd
        if(n % 2 != 0){
            halfPowerSq = a * halfPowerSq;
        }

        return halfPowerSq;
    }


    public static void main(String[] args) {
        int a = 2;
        int n = 5;
        System.out.println(optimizedPower(a, n));
    }
    
}
