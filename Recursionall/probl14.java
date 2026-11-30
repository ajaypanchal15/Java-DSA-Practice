package Recursionall;
/*  paytm interview question
problem 14
Binary Strings Problem
Print all binary strings of size N without consecutive ones.
"0101010101010111110000101011111000010101110"
1) base case
n=0 "" empty
2) kaam
last place -->f(n) nth place
3) call
f(n-1)



*/
public class probl14 {

    public static void printBinaryString(int n, int lastPlace, String str){  //stringbuilder k sath str.append use hota hai 

        //base case
        if(n == 0){
            System.out.println(str);
            return;
        }


        //kaam
        //if(lastPlace == 0){
            //sit 0 on chair n
          //  printBinaryString(n-1, 0, str.append("0"));
           // printBinaryString(n-1, 1, str.append("1"));

        //}else{
          //  printBinaryString(n-1, 0, str.append("0"));
        //}


        //isko or short me likh skte hai
        printBinaryString(n-1, 0, str+"0");
        if(lastPlace == 0) {
            printBinaryString(n-1, 1, str+"1");
        }
    }
    public static void main(String[] args) {
        printBinaryString(3, 0, "");
        
    }
    
}
