package constructor;
class Student1 {
    int number;
    String name;
    Student1(int number, String name){
        this.name =name;
        this.number = number;
    }
}

public class Mainto {
    public static void main(String[] args){
        Student1 student = new Student1(4,"mirai");
        System.out.println(student.name);
        
    }
}
