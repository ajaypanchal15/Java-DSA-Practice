package StringsCC;

public class que2direction {

    public static float getPath(String path){
        int  x = 0, y = 0;

        for(int i=0; i<path.length(); i++){  //time complexity ()n bigo of n
            char dir = path.charAt(i);
            //South
            if(dir == 'S'){
                y--;

            }
            //North
            else if(dir == 'N'){
                y++;
            }
            //West 
            else if(dir == 'W'){
                x--;
            }
            //East
            else{
                x++;
            }

        }
        int x2 = x*x;
        int y2 = y*y;

        return (float)Math.sqrt(x2 + y2);  //float typecast krr diya
    }

    //function
    public static String substring(String str, int si, int ei){
        String substr = "";
        for(int i=si; i<ei; i++){
            substr += str.charAt(i);
        }
        return substr;
    }

    public static void main(String[] args) {
        String path = "WNEENESENNN";
        System.out.println(getPath(path));

        //substring 
        String str = "HelloWorld";
        System.out.println(str.substring(0, 5)); //inbuilt
        //System.out.println(substring(str, 0, 5));
    }
    
}
