package StringsCC;

public class stringbuilder {

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("");
        for(char ch = 'a'; ch<='z'; ch++ ){
            sb.append(ch);
            // abcdefghijklmnopqrstu
            // time complexity = o(26) bigo
        }
        System.out.println(sb);
        System.out.println(sb.length());
    }
    
}
