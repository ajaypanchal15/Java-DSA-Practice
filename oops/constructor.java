package oops;

public class constructor {

    public static void main(String[] args) {
        Student s1 = new Student("Ajay");  //ese hmare name ki initialization ho jati hai
        // constructor me ye value means name pass kiya
        System.out.println(s1.name);
       // Student s2 = new Student();
       // Student s3 = new Student(123);
       // Student s4 = new Student("aman", 1234);  ye nhi ho skta iss se error aaye ga 
       s1.name = "bheemda";
       s1.roll = 456;
       s1.password = "abcd";
       s1.marks[0] = 100;
       s1.marks[1] = 90;
       s1.marks[2] = 80;


       Student s5 = new Student(s1);  //copy krr liya
       s5.password = "xyz";
       s1.marks[2] = 100; //then change

       for(int i=0; i<3; i++){
        System.out.println(s5.marks[i]);
       }

       
        
    }
    
}
class Student {
    String name;
    int roll;
    String password;
    int marks[];


     //shallow copy constructor
   // Student(Student s1) {
     //   marks = new int[3];
      //  this.name = s1.name;
      //  this.roll = s1.roll;
      //  this.marks = s1.marks;
        
    //}

    //deep copy constructor
    Student (Student s1){
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        for(int i=0; i<marks.length; i++){
            this.marks[i] = s1.marks[i];
        }
    }


// ye parameterized constructor hai 

    Student(String name){//function     or ye sara constructor hai (String name)isme hmm add kr skte hai or ye argument hai
        marks = new int[3];
        this.name = name;
        System.out.println("constructor is called.....");    
    }

   

    //non-parametorized
    Student(){
        marks = new int[3];
        System.out.println();
    }

    Student(int roll){
        marks = new int[3];
        this.roll = roll;
    }
}
