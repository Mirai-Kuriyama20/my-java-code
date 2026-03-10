public class OOP {
    public static void main(String[] args){
        Student s1= new Student();
        System.out.println("the name of student:"+s1.age);
        System.out.println("the age of student:"+s1.name);
        s1.st();
    }
}
class Student{
    int age= 20;
    String name= "mirai";
    void st(){
        System.out.println("the student is study");
    }
}