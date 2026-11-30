package Recursionall;
//Problem 7
//WAF to find the first occurence of an element in an array
//arr[8 3 6 9 5 10 2 5 3] key=5,, yha index 4 bne ga
public class probl7 {

    public static int firstOccurence(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        }
        if(arr[i] == key){
            return i;

        }

        return firstOccurence(arr, key, i + 1);
    }

    public static void main(String[] args) {
        int arr[] = {8, 3, 6, 9, 5, 10, 2, 5, 3};
        System.out.println(firstOccurence(arr, 5, 0));
        
    }
    
}
