package BackTracking;

/*
Find Permutations (Maths me permutation means arrangements)
Find & print all permutations of a String.
"abc"
abc,acb,bca,cab,cba

///// Approach //////


*/
public class findPermutations {

    public static void findPermutations(String str, String ans){
        //base case
        if(str.length() == 0){
            System.out.println(ans);
            return;
        }

        //recurtion   time complexity ()n logn
        for(int i=0; i<str.length(); i++){
            char curr = str.charAt(i);
            //"abcde" = "ab" + "de" = "abde"
            String NewStr = str.substring(0, i) + str.substring(i+1);
            findPermutations(NewStr, ans+curr);
        }
    }
    public static void main(String[] args) {
        String str = "abc";
        findPermutations(str, "");
        
    }
    
}
