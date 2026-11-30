package Recursionall;
// Problem 8
// WAF to find last occurence of an element in an array
//arr[] = {8, 3, 6, 9, 5, 10, 2, 5, 3} ,, i=4,i=7 ,,,key=5 
//first look forward thin compare withself
public class probl8 {

    public static int lastOccurence(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        }
        int isFound = lastOccurence(arr, key, i+1);
        if(isFound == -1 && arr[i] == key){
            return i;
        }

        return isFound;
    }

    public static void main(String[] args) {

       // int arr[] = {5, 5, 5, 5};
        int arr[] = {8, 3, 6, 9, 5, 10, 2, 5, 3};
        System.out.println(lastOccurence(arr, 5, 0));
    }
    
}
