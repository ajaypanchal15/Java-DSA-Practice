package dividconque;
//agerage case me time complexity --> o(nlogn)
//---------> worst case me time ---> o(n^2)
//----------> space ---------> o(1)
/*
sbb pivot and partition (array)k arround chlta hai  [6|3|9|8|2|5] 
1) pivot(last element) (pivot 5)      ---------small<5>big----------     
2) partition(parts) 
3) Quick sort(left) part call
   Quick sort(right) part call


*/
public class quicksort {

    public static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void quickSort(int arr[], int si, int ei){
        if(si >= ei){
            return;
        }
        //last element
        int pindx = partition(arr, si, ei);
        quickSort(arr, si, pindx-1); // left part
        quickSort(arr, pindx+1, ei); //right part
    }

    public static int partition(int arr[], int si, int ei){
        int pivot = arr[ei];
        int i = si-1; //to make place for elements smaller than pivot

        for(int j=si; j<ei; j++){
            if(arr[j] <= pivot){
                i++;
                //swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }

        i++;
        int temp = pivot;   //pivot variable hai 
        arr[ei] = arr[i];   //wrong way(pivot = arr[i])
        arr[i] = temp;
        return i;

    }

    public static void main(String[] args) {
        int arr[] = {6,3,9,8,2,5,-5}; 
        quickSort(arr,0,arr.length-1); 
        printArr(arr); 
    }
    
}
/*
############-----IMPORTANT (INTERVIEW)-----###############
time complexity
Worst Case in Quick Sort
worst case occurs when pivot is always the smallest or the largest element.

jbb array sort ho or last element sbse bda ho
yaani accending order me 
o(n^2) complexity


*/
