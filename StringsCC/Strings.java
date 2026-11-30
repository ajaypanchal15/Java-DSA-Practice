
package StringsCC;
//import java.util.*;
public class Strings {
    public static void printLetters(String str){
        for(int i=0; i<str.length(); i++){ //()paranth-- kuki ye function hai
            System.out.print(str.charAt(i) + "");

        }
        System.out.println();
    }
    
    public static void main(String[] args) {
       // char arr[] = {'a', 'b', 'c', 'd'};
       // String str = "abcd";
       // String str2 = new String("xyz");

        // String are IMMUTABLE == we can't change it

        //For input
       // Scanner sc = new Scanner(System.in);
       // String name;
       // name = sc.nextLine(); //function hai ye string ka
       // System.out.println(name); 

        //String fullName = "Tony Stark";
        //System.out.println(fullName.length());  // ye ak function hai 

        //Concatenation
        String firstName = "Ajay";
        String lastName = "Panchal";
        String fullName = firstName + " " + lastName;
        System.out.println(fullName + "is this");
        System.out.println(fullName.charAt(1));

        printLetters(fullName);

    }
    
}
