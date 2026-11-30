package BitManipulation;

public class que1oddeven {
    public static void oddOrEven(int n){
        int bitMask = 1;
        if((n & bitMask) == 0) {
            //even number
            System.out.println("even number");
        }
        else{
            System.out.println("odd number");
        }
     }

     //operations
     public static int getIthBit(int n, int i){
        int bitMask = 1<<i;
        if((n &  bitMask) == 0){
            return 0;
        }
        else{
            return 1;
        }
     }

     //SetIthBit
     public static int setIthBit(int n, int i){
        int bitMask = 1<<i;
        return n | bitMask;
    }

    //Clear IthBit
    public static int clearIthBit(int n, int i){
        int bitMask = ~(1<<i);
        return n & bitMask;
    }
    //Update ithBit
    public static int updateIthBit(int n, int  i, int newBit){
        //if(newBit == 0){
        //    return clearIthBit(n, i);
        //}
        //else{
        //    return setIthBit(n, i)
        //}
        n = clearIthBit(n, i);
        int BitMask = newBit<<i;
        return n | BitMask;
    }

    //clear last i bits
    public static int clearIBits(int n, int i){
        int bitMask = (~0)<<i;
        return n & bitMask;
    }

    //Clear Range of Bits
    public static int clearIBitsinRange(int n, int i, int j){
        int a = ((~0)<<(j+1));
        int b = (1<<i)-1;
        int bitMask = a | b;
        return n & bitMask;

    }

    //que 2 
    //check if a number is a power of 2 or not
    public static boolean isPowerofTwo(int n){
        return (n&(n-1))  == 0;
    }
    //que 3
    //count set bits in a number
    public static int countSetBits(int n){
        int count = 0;
        while(n > 0){
            if((n & 1) !=0){ //check our LSB
                count++;
            }
            n = n>>1;
        }
        return count;
    }

    //fast Exponention
    public static int fastExpo(int a, int n){
        int ans = 1;
        while(n > 0) {
            if((n & 1) != 0) {  //check LSB
                ans = ans * a;
            }
            a = a * a;
            n = n>>1;
        }
        return ans;
    }
    
    public static void main(String[] args) {
        oddOrEven(3);
        oddOrEven(11);
        oddOrEven(14);
        System.out.println(getIthBit(10, 2));
        System.out.println(setIthBit(10, 2));
        System.out.println(clearIthBit(10, 1));
        System.out.println(updateIthBit(10, 2, 1));
        System.out.println(clearIBits(15, 2));
        System.out.println(clearIBitsinRange(10, 2, 4));
        System.out.println(isPowerofTwo(8));
        System.out.println(countSetBits(10));
        System.out.println(fastExpo(3, 5));
    }

}
