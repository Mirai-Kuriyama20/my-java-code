package constructor;
 class Student
 {
     Student(){
         System.out.println("Hello World");
     }

 }
class Teacher
{
   Teacher(){
       System.out.println("Teacher");
   }
}

public class Main {
    public static void main(String[] args){
        //Student1 student = new Student1();
        System.out.println("Hello");
        Teacher teacher = new Teacher();
    }
}
