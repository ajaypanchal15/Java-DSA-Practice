package Recursionall;
/*
problem 13
Friends Pairing Problem
Given n friends, each one can remain single or can be paired up with some other friend. EAch friend can be paired only once. Find out the total 
number of ways in which friends can remian sibgle or can be paired up.

choice
1) single --> (n-1) --->f(n-1)
2) pair --> (n-1)*f(n-2)

total ways ---> f(n-1)+(n-1)*f(n-2)  [formula]


*/

public class probl13 {

    public static int friendsPairing(int n){

        //base case
        if(n == 1 || n == 2){
            return n;
        }

        //choice
        //single
        //int fnm1 = friendsPairing(n-1);

        //pair
        //int fnm2 = friendsPairing(n-2);
        //int pairWays = (n-1) * fnm2;

        //total ways
        //int totalWays = fnm1 + pairWays;
        //return totalWays;


        //yhe sbb kuch short krr diya hmne
        return friendsPairing(n-1) + (n-1) * friendsPairing(n-2);
    }


    public static void main(String[] args) {
       System.out.println (friendsPairing(3));
        
    }
    
}
