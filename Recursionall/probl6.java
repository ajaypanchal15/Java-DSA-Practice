package Recursionall;
//problem 6
//Check if a given array is sorted or not 
//accending order me kre ge isse
//1 2 to vaise hi solve kre ge or 3 4 5 6 7 ko recurtion se solve kre ge,,,, hmm ise loop se bhi krr skte hai prr kre ge recurtio se

public class probl6 {

    public static boolean isSorted(int arr[], int i) {
        if(i == arr.length-1){  //BASE CASE
            return true;

        }
        if(arr[i] > arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);
    }
    public static void main(String[] args) {
        int arr[] ={1, 2, 3, 4};
        System.out.println(isSorted(arr, 0));
        
    }
    
}
/*
Stack Analysis


*/
