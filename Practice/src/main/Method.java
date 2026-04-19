package main;

import model.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Method {
    Scanner scanner = new Scanner(System.in);
    Service service = new Service();
    public void findAll() throws SQLException {
      service.findall().forEach(student -> System.out.println(student));
    }
    public void update() throws Exception{
        System.out.println("please enter the id");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("please enter the name");
        String name = scanner.nextLine();
        System.out.println("please enter the age");
        int age = scanner.nextInt();
        service.update(new Student(id,name,age));
        System.out.println("done");
        service.findall().forEach(student -> System.out.println(student));
    }
    public void delete() throws Exception{
        System.out.println("please enter the id");
        int id = scanner.nextInt();
        scanner.nextLine();
        service.delete(id);
        System.out.println("done");
        service.findall().forEach(student -> System.out.println(student));
    }
    public void findByName() throws Exception{
        System.out.println("please enter the name");
        String name = scanner.nextLine();
        List<Student> students = service.findByName(name);
        System.out.println(students);
    }
    public boolean checkscore(){
        System.out.println("please enter the score");
        int score = scanner.nextInt();
        scanner.nextLine();
        while(score<0||score>10){
            System.out.println("please enter the number 1 to 10");
             score = scanner.nextInt();
            scanner.nextLine();
        }
        if(score<=5){
            return false;
        }
    return true;}
}
