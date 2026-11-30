package arrays;
//linear search
public class linearsearch {
    public static int LinearSearch(int numbers[], int key){

        for(int i=0; i<numbers.length; i++){
            if(numbers[i] == key){
                return i;
            }
        }
        return -1; //it means key exist nhi krti
    }
    public static void main (String args[]){
        int numbers[] = {2, 4, 6, 8, 10, 12, 14, 16};
        // String menu[] = {"dosa", "chole bhature", "samosa" ...}
        int key = 12;

       int index = LinearSearch(numbers, key);
       if(index == -1){
        System.out.println("Not found");
       }
       else{
        System.out.println("Key is at index : " + index);
       }
    }
    
}
