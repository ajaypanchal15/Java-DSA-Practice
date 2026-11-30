package dividconque;
// Interviewer direct ask question
//Merge Sort  ---> time complexity nlogn
/*
accending
unsorted -> |6|3|9|5|2|8|     ------>left|6|3||9|  right|5|2||8|  (9,8)sorted hai  ----->|6||3| sorted, |5||2| sorted
sorted -> |2|3|5|6|8|9|    
Approach
1) to divide --> array mid nikale ge
BASE CASE means already sort hai chize (starting index > ya =  ending index)
kaam kya kiya
2) left or right nikal de recurtion se sort krke 
mergeSort(left)
mergeSort(right)
3) merge (temperory array use krke)
*/
public class mergsort {

    public static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }    

    public static void mergesort(int arr[], int si, int ei){
        //BASE CASE
        if(si >= ei){
            return;

        }


        //kaaam
        int  mid = si + (ei - si)/2; //(si+ei)/2
        //ye yha recursive functio
        // n hai 
        mergesort(arr, si, mid); //left part
        mergesort(arr, mid+1, ei); //right part 
        merge(arr, si, mid, ei);
    }

    public static void merge(int arr[], int si, int mid, int ei){
        //left(0,3)=4  right(4,6)=3 -->6-0+1=7 YE HME YAAD RKHNA HAI 
        int temp[] = new int[ei-si+1];
        int i = si; //iterator for left part
        int j = mid+1; //iterator for right part
        int k = 0; //iterator for temp arr

        while(i <= mid && j <= ei){
            if(arr[i] < arr[j]){
                temp[k++] = arr[i++];
            }
            else{
                temp[k++] = arr[j++];
            }
            
        }
        //left part 
        while(i <= mid){
            temp[k++] = arr[i++];  //ye yha combine krke +krr diya
        }

        //right part
        while(j <= ei){
            temp[k++] = arr[j++];
        }

        //copy temp to my original arr
        for(k=0, i=si; k<temp.length; k++, i++){
            arr[i] = temp[k];  //ye yha hmne copy krr diya

        }
    }

    public static void main(String[] args) {
        int arr[] = {6, 3, 9, 5, 2, 8};
        mergesort(arr, 0, arr.length-1);
        printArr(arr );
    }
}
