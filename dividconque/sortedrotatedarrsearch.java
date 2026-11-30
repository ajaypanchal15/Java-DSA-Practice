package dividconque;
/*
############-------INTERVIEW---------###############
Search in Rotated Sorted Array (isme sare cases ko handle krna hota hai)
input: sorted rotated array with distinct numbers(in ascending order) It is rotated at pivot (jaise pen ka hath se pkdne vala part) point. Find the index of given element.
[4|5|6|7|0|1|2]  target =0   ,outout =0

linear search krke (bhi kr skte hai) 1 1 ko check krke
hme ise logn me krna hai using divide & conquer ->to iske liye modified binary search array use krte hai
ise diagram ki form me visualize krna important hai
|/__ esa diagram bne ga

Approach
[4|5|6|7|0|1|2] tar = 0
case1: mid on L1 arr[si] <= mid
        Case a: L1 left (si =< tar <= mid)
        Case b: mid right   >>>>>>>else
case2: mid on L2  arr[mid] <= arr[ei]
        Case c: L1 right(mid =< tar <= ei)
        case d: mid left   >>>>>else


*/

public class sortedrotatedarrsearch {
    public static int search(int arr[], int tar, int si, int ei){
        //base case
        if(si >  ei){
            return -1;
        }

        //kaam
        int mid = si + (ei-si)/2; //(si+ei)/2

        //case FOUND
        if(arr[mid] == tar){
            return mid;

        }

        //mid on L1
        if(arr[si] <= arr[mid]){
            //case a : left search
            if(arr[si] <= tar && tar <= arr[mid]) {
                return search(arr, tar, si, mid-1);

            }
             else{
            //case b : right
            return search(arr, tar, mid+1, ei);
        }
        }

        //mid on L2
        else{
            //case c : right
           if(arr[mid] <= tar && tar <= arr[ei]){
            return search(arr, tar, mid+1, ei);
           }
           else{
            //case d : left
            return search(arr, tar, si, mid-1);
           }
        }


    }



    public static void main(String[] args) {
        int arr[] = {4,5,6,7,0,1,2};
        int target = 5; //output -> 4
        int tarIndx = search(arr, target, 0, arr.length-1);
        System.out.println( tarIndx);

        
    }
    
}
