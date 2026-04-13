package controller;

import model.Student;
import repository.studentRepository;
import service.StudentSerivice;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class StudentMethod {
    private StudentSerivice serivice = new StudentSerivice();
    private Scanner scanner = new Scanner(System.in);

    public void addStudent() throws Exception {
        System.out.println("please enter the id:");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("please enter the name:");
        String name = scanner.nextLine();
        System.out.println("please enter the age:");
        int age = scanner.nextInt();
        scanner.nextLine();
        serivice.insert(new Student(id,name,age));
        System.out.println("student add");
    }
    public void viewStudentById() throws Exception {
        System.out.println("please enter the id:");
        int id = scanner.nextInt();
        scanner.nextLine();
        List<Student> students = serivice.findById(id);
        if(!students.isEmpty()){
            System.out.println(students.get(0));
        }
        else{
            System.out.println("No student in the list");
        }
    }
    public void updateStudent() throws Exception {
        System.out.println("please enter the id:");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("please enter the name:");
        String name = scanner.nextLine();
        System.out.println("please enter the age:");
        int age = scanner.nextInt();
        scanner.nextLine();
        serivice.update(new Student(id,name,age));
        System.out.println("student update");
    }
    public void deleteStudent() throws Exception{
        System.out.println("please enter the id:");
        int id = scanner.nextInt();
        scanner.nextLine();
        serivice.delete(id);
        System.out.println("student delete");
    }
    public void findAll() {
        serivice.findAll().forEach((student -> System.out.println(student)));
    }
    public void showMenu(){
        System.out.println("1.Add student");
        System.out.println("2.View student");
        System.out.println("3.View all");
        System.out.println("4.update student");
        System.out.println("5.delete student");
        System.out.println("6.exit");
        System.out.println("7.view by name");
    }
    public void findByName() throws Exception {
        System.out.println("please enter the name:");
        String name = scanner.nextLine();
        List<Student> students = serivice.findByName(name);
        if(!students.isEmpty()){
            System.out.println(students);
        }
        else{
            System.out.println("Can't not find that student ");
        }
    }
}
