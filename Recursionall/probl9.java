package Recursionall;
//Print x^n   ,,,x=2 ,n=10   x^n-> x*x^n-1--> x*x^n-2---> x*x^n-3
//2^10 ----> 10
public class probl9 {

    public static int power(int x, int n){
        if(n == 0){  //BASE CASE
            return 1;
        }
        //int xnm1 power(x, n-1);
        //int xn = x*xnm1;
        //return xn;

        return x *  power(x, n-1); //RECURTION
    }


    public static void main(String[] args) {
        System.out.println(power(2, 10));
    }
    
}
