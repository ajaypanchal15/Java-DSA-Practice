package oops;

public class methodoverl {
    public static void main(String[] args) {
        Calculator calc = new Calculator();  //object bna liya
        System.out.println(calc.sum(1, 2));
        System.out.println(calc.sum((float)1.5, (float)2.5));  //float se typecast krr liya
        System.out.println(calc.sum(1,2, 3));
        Deer d = new Deer();//deer ka object
        d.eat();
        
    }
    
}

// method overriding
class Animal {
    void eat(){
        System.out.println("eats anything");
    }
}

class Deer extends Animal {
    void eat(){
        System.out.println("eats grass");
    }
}
class Calculator {
    int sum(int a, int b) {
        return a + b;

    }
    float sum(float a, float b){
        return a + b;
    }
    int sum(int a, int b, int c){
        return a + b + c;
    }
}
