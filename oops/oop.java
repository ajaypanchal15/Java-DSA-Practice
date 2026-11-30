package oops;

public class oop {
    public static void main (String args[]){  //Main function hai ye program ki starting hoti hai
        //public keyword hai 
        //static access specifier hai
        //void return type void hai jo return hota hai                                     
        //main function public or static hona zroori hai 


        Pen p1 = new Pen(); //created a pen object called p1
        // pen class hai , p1 name hai, new keyword hai , pen() pen ka name >> ye constructor hai SPecial type function hota hai 
        p1.setColor("Blue");  //.dot operator ka use kiya uska function call krne k liye
        System.out.println(p1.color);
        p1.setTip(5);
        System.out.println(p1.tip);
        //p1.setColor("yellow"); //is se acha hmm isse simple way me likh skte hai
        p1.color = "yellow"; // ye way hai vo
        System.out.println(p1.color);

        BankAccount myAcc = new BankAccount();
        myAcc.username = "AjayPanchal";
        myAcc.setPassword("158911"); 
    }
    
}

//Access modifiers
class BankAccount {
    public String username;
    private String password;
    public void setPassword(String pwd){
        password = pwd;
    }

}
class Pen{  //Class
    String color;
    int tip;

    void setColor(String newColor){  // function
        color = newColor;
    }

    void setTip(int newTip){
        tip = newTip;
    }

}

class Students{ //Class
    String name;
    int age;
    float percentage; //cgpa

    void calcPercentage(int phy, int chem, int math){  //Function
        percentage = (phy + chem + math) / 3;
    }
}
