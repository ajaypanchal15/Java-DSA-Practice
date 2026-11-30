package oops;

public class inheritence {
    public static void main(String[] args) {
       // Fish shark = new Fish(); //object bna liya
        //shark.eat();

       // Dog dobby = new Dog();
       // dobby.eat();
       // dobby.legs = 4;
       // System.out.println(dobby.legs);
    }
    
}
//Base class
class Animal{
    String color;
    void eat(){  //function
        System.out.println("eats");
    }
    void breathe(){
        System.out.println("breathes");
    }
}

//hierarchial inheritance
class Mammals extends Animal{
  //  int legs;
  void walk() {
    System.out.println("walks");
  }
}

//class Dog extends Mammals {
  //  String breed;
//}

class Fish extends Animal {
    void swim() {
        System.out.println("Swim");
    }
}

class Bird extends Animal {
    void fly() {
        System.out.println("Fly");
    }
}

//Derived class  // Subclass
//class Fish extends Animal{
//    int fins;

//    void swim(){  //function
//        System.out.println("swims in water");
//    }
//}
