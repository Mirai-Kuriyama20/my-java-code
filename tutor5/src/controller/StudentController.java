package controller;

import model.Student;
import service.StudentSerivice;

import java.util.List;
import java.util.Scanner;

public class StudentController {
    StudentMethod studentMethod = new StudentMethod();
    private Scanner scanner = new Scanner(System.in);
    public void run() throws Exception{
        while(true){
            studentMethod.showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 3 -> studentMethod.findAll();
                case 6 -> {return;}
                case 1 -> studentMethod.addStudent();
                case 4 ->studentMethod.updateStudent();
                case 5-> studentMethod.deleteStudent();
                case 2->studentMethod.viewStudentById();
                case 7 -> studentMethod.findByName();
                default-> System.out.println("please enter the number 1 to 6");
            }
        }
    }
}
