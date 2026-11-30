package Recursionall;
/*
problem 11
Tiling problem 
Given a "2x n" board and tiels of size "2x1", count the number of ways to tile the given board using the 2x1 tiles. (A tile can either be placed horizentally or vertically.)
3 chize honi chaiye 
1) base case 2) kaam 3) call inner f(x)
choice leni hoti hai ki tile ho horizontally - place kre ya vertically | palce kre
n=1 then way 1
n=2 then way 2
n=3 then way 3
###### 1st logic ---- VERTICAL place (fill 2xn-1--> f(n-1) --> vertical + f(n-1))
###### 2nd logic ---- horizontally place ---> horiontal + f(n-2) = 2xn-1
##@@ f(n-1) + f(n-2) = Total ways 

*/
public class probl11 {

    public static int tilingProblem(int n){ // 2*n(floor size)

        //BASE CASE
        if(n == 0 || n == 1){
            return 1;
        }

        //kaam
        //vertical choice

        int fnm1 = tilingProblem(n-1);

        //horizontal choice
        int fnm2 = tilingProblem(n-2);

        int totalWays = fnm1 + fnm2;
        return totalWays;

    }

    public static void main(String[] args) {
        System.out.println(tilingProblem(3));
    }
    
}
