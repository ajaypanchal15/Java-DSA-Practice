package oops;

public class super1 {
    public static void main(String[] args) {
        Horse h = new Horse();
        System.out.println(h.color);
    }
    
}
class Animal{
    String color;
    Animal(){  //animal constructor bna diya hmne
        System.out.println("animal constructor is called.....");
    }
}
class Horse extends Animal {
    Horse(){  //constructor
       // super(); //iss se animal class ka constructor call ho jaye ga
        //super mtlb immidate parent class
        super.color = "brown";
        System.out.println("Horse constructor is called");
    }
}