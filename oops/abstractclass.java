package oops;

public class abstractclass {
    public static void main(String[] args) {
        Horse h = new Horse();
        h.eat();
        h.walk();
        System.out.println(h.color);

        Chicken c = new Chicken();
        c.eat();
        c.walk();
        
      //  Animal a = new Animal() {};  ,, abstract class ka obj nhi bna skte

      Mustang myHorse = new Mustang();
        //Animal -> Horse -> Mustang
    }
    
}
abstract class Animal {
    String color;

    Animal(){
        System.out.println("animal constructor called");
      //  color = "brown";  // ye yha hmne constructor bna liya 
    }
    void eat(){
        System.out.println("animal eats");
    }
    abstract void walk(); //abstract me hmm impliment nhi krr skte (or ye function hai)
}
class Horse extends Animal {
    Horse(){
        System.out.println("Horse constructor called");
    }
    void changeColor(){
        color = "dark brown";
    }
    void walk(){
        System.out.println("walks of 4 legs");
    }
}

class Mustang extends Horse {
    Mustang(){
        System.out.println("Mustang constructor called");
    }

}
class Chicken extends Animal {
    void changeColor(){
        color = "yellow";
    }
    void walk(){
        System.out.println("walks on 2 legs");
    }
}
