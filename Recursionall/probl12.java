package Recursionall;
/*
problem 12
Remove Duplicates in a String 
"appnnacollege"  ---> apncoleg final string with unique characters

inn sbb k liye Hashset use hota hai

array --> map(boolean) 26 |0|1|2|3|4| | | | | | | | | | | | |25|26|
newString (SB) idx String index 
 Type conversion in expression --->cahr to int
 'c'-'a' = 2
 index(map) = current - 'a' (formula)
 
 recurtion se solve karna
 1) base case
 index = 0 to n -> Strlength
 2) kaam
 char -> present in map ->newStr
 3) index k liye call
 idx -> idx + 1
 f(idx) ->f(idx+1)
*/
public class probl12 {

    public static void removeDuplicates(String str, int idx, StringBuilder newStr, boolean map[] ){
        if(idx == str.length()){
            System.out.println(newStr);
            return;
        }

        //kaaam
        char currentChar = str.charAt(idx);
        if(map[currentChar - 'a']  == true) {
            //duplicate char
            removeDuplicates(str, idx+1, newStr, map);
            
        }
        else{
            map[currentChar - 'a'] = true;
            removeDuplicates(str, idx+1, newStr.append(currentChar), map); // append new char jud jaye ga yha
        }
    }

    public static void main(String[] args) {
        String str = "appnnacollege";
        removeDuplicates(str, 0, new StringBuilder(""), new boolean[26]);
    }
    
}
