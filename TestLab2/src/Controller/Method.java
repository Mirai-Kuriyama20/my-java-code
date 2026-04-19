package Controller;

import Entity.Student;
import Service.StudentService;

import java.util.Scanner;

public class Method {
    StudentService service = new StudentService();
    Scanner scanner = new Scanner(System.in);
    public void add() throws Exception {
        System.out.println("please enter the id ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("please enter the name");
        String name = scanner.nextLine();
        System.out.println("please enter the age");
        int age = scanner.nextInt();
        scanner.nextLine();
        service.create(new Student(id,name,age));

        System.out.println("done");
    }
    public void update() throws Exception{
        System.out.println("please enter the id");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("please enter the name");
        String name = scanner.nextLine();
        System.out.println("please enter the age");
        int age = scanner.nextInt();
        scanner.nextLine();
        service.update(new Student(id,name,age));
        System.out.println("done");
    }
    public void viewStudentById() throws Exception{
        System.out.println("please enter the id");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println( service.findById(id));
    }
    public void delete() throws Exception {
        System.out.println("please enter the id");
        int id = scanner.nextInt();
        scanner.nextLine();
        service.delete(id);
        System.out.println("done");
    }
    public void findAll() throws Exception{
        service.findAll().forEach(student -> System.out.println(student));
    }
}
