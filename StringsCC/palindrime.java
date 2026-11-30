package StringsCC;

public class palindrime {
    public static boolean isPalindrome(String str){
        for(int  i=0; i<str.length()/2; i++){
            int n = str.length();
            if(str.charAt(i) != str.charAt(n-1-i)){
                //not a palindrome
                return false;

            }
        }
        return true;
    }
    public static void main(String[] args) {
        String str = "racecar";
        String str2 = "noon";
        String str3 = "madam";
        String str4 = "ajay";

        System.out.println(isPalindrome(str));
        System.out.println(isPalindrome(str2));
        System.out.println(isPalindrome(str3));
        System.out.println(isPalindrome(str4));
    }
    
}
