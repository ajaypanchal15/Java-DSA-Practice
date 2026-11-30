package TimeSpacecomplexity;
/*
Order Complexity Analysis
Amount of Space or Time taken up by an algorithm/code as function of input size.
Not the actual time taken. 
arr[1|8|-1|2|5|4] largest element byyyy linear search
case 1 : time (infinity) function of n time(infinity)n  Linear search ---> worst case
case 2 : time is constatnt time (not functon)n  --->constant operation

Time complexity nikalne k liye 
1) experimental analysis
2) Theoritical analysis   ye use hota hai interview or bhot sari jghe pe

*/

public class ordercomplexityanalysis {

    public static void main(String[] args) {
        
    }
    
}

/*
# Big O Notation   ----> upper bound ->iss se zyada nhi ho skta or na hi is se zyada time le skta
time => an^2+bn+c    f(n) =
1) ignore constants
2) largest terms (+-) ye term hoti hai 
Note - We always try to find worst case complexity

# Big Omega Notation  ---->Lower bound ->best case hota hai ye 

# Big Theta   ----> Worsta case or Best case time complexity dono same ho use khte hai


#############// common complexities

1) O(2^n)   ---> exponential time complexity real time me ye achi nhi hoti
2) O(n^2)
3) O(n)
4) O(log n)
5) O(1)



##########@@@@@@@@@@@@@@@@
Space Complexity  ---> memory or space leta hai ye yha 1)heap-> objects 2) stack-> sunction
input space + auxiliary space  (auxiliary means temp extra space)
s|__i diagram


merge sort me time copmtexity --->O(nlogn)
Quick sort me time complexity --->O(n^2)
dono ka worst case apply kre to O(nlogn) best apply kre ga

_______________________
Theoretical Analysis
--------------------
Loop based examples
Sorting/Searching
Recursive Problems


!Loops 
Simple Loop bigOn

ye for loop LINEAR SIZE or linear k liye use kiya jata hai
for(int i=0; i<n; i++){
    //some constant work
    //is done in this loop
}

!loops
Nested loop 1

yha time complexity n^2 k brabr aaye gi
for(int i=0; i<n; i++){
    for(int j=i+1; j<n; j++){
        //some constant work
        //is done in this loop
    
        }
    }


! loops
Nested loop 2

yha time complexity O(n^2) k brabr hogi
for(int i=0; i<n; i++){
    for(int j=0; j<1; j++;){
    //some constant work
    //is done is this loop
    }    

}


! loops 
Nested loop 3


yha time complexity O(n)bigon k brabr hogi 
//some  k<n
for(int i=0; i<n; i=i+k ){
    for(int j=i+1; j<=k; j++){
    //some constant work
    //is done is this loop
    
    }

}


! 
sorting
Bubble Sort(worst case & best case)

public static void bubbleSort(int arr[]){
for(int turn=0; j<arr.length-1; turn++){
    for(int j=0; j<arr.length-1-turn; j++){
        if(arr[j] > arr[j+1]){
            //swap
            int temp = arr[j];
            arr[j] = arr[j+1];
            arr[j+1] = temp;
            }
         }
      }
 }
      [decending] se [accending] me
      worst case me (time complexity)
      n ->outer loop
      inner loop => ntimes
      1) n=> nk
      2) n=> 2nk
      3) n=> 3nk
      4) n=> 4nk
      n=> n*n ->n^2k
      O(n^2k)
      O(n^2)

      OPTIMIZED BUBBLE SORT
      isme time complexity kya hiti hai
      worst case me = O(n^2)
      best case me = O(n)
      
      public static void modifiedbubblesort(int arr[]){
      for(int turn=0; turn<arr.length-1; turn++){
        boolean swapped = false;
        for(int j=0; j<arr.length-1-turn; j++){
            if(arr[j] > arr[j+1];){
                //swap
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;

                swapped = true;
                }
            }
            if(swapped == false){
            break;
            }  
        }
    }    


! BINARY SEARCH TREE

BS --> O(logn)
LS -->O(n)


public static int binSearch(int arr[], int key){
int start = 0;
int end = arr.length-1;

while(start <= end)/2;{
    //case 1
    if(arr[mid] == key){
    return mid;
    }
    else if(arr[mid] <key){
        start = mid + 1;
        }
        else{
            mid = mid-1; }
        }
    }
        return -1;
}



! Recursive Algorithm

Linear -> f(n) = [_] + f(n-1)
D&C    -> merge f(n)= f(n/2)+f(n/2)+[_]

1) method) Total work done =(no of calls * work in each call)

2) method) Recerrence Equation

3) method) Space Complexity= (max depth * memory in each call)



#   Recurtion [work  done  =n*k, = O(n)]  ,, space complexity = max depth * each m/m  (k)  ==O(n)
(FACTORIAL)
public static int fact(in n ){
    if(n == 0){
        return 1;
        }
    return n * fact(n - 1);
}


#   Sum of n

time & space complexity dono O(n) aaye gi 

static int sum(int n){
IF(n == O){
    Return 0;
    }
    
    return n + sum(n-1);
}


#   fibonacci     (D&C)

space complex = O(n) ,, time complex = 2^n
public class fibonacci {
    static int fib(int n) {
    if(n == 0 || n == 1){
        return n;
        }
        return fib(n - 1) + fib(n - 2);
        }
    }


! Merge Sort
Recurtion


time complexity = n*logn
kuki hrr barr calls logn lge gi ,, or hr 1 single call me n kaam hoga

space complexity = O(n)
ye iss liye aati hai kuki hmm temp arr use krte hai merge sort k andr

public static void mergeSort(int arr[], int si, int ei){
    if(si >= ei){
        return;
    }
    int mid = si + (ei - si)/2;  // or = (si + ei) /2;
    mergeSort(arr, si, mid);
    mergeSort(arr, mid+1, ei);

    merge(arr, si, mid, ei);
    }



! Recurtion
Power Function 1

public static int power(int a, int n) {
if(n == 0){
    return 1; 
    }
    
    return a * power(a, n-1);
}



Power Function 2

public static int power2(int a, int n){
if(n==0){
    return 1;
    }
    int halfPowerSq = power2(a, n/2) * power2(a, n/2);
    
    if(n%2 !=0) {  //a is odd
        return a * halfPowerSq;
    }
    
    return halfPowerSq;
    }




Power Function 3

iski time complexity log n hai 

public static int power3(int a, int n){
if(n == 0;) {
    return 1; 
    }
    int halfPower = power3(a, n/2);
    int halfPowerSq = halfPower * halfPower;
    
    if(n%2 != 0) { // a is odd
        return a * halfPowerSq;

    }
    
    return a * halfPowerSq;
    }


How to approach Questions ?

brute force (logical) approach  fir optimize krna hai 
*/
