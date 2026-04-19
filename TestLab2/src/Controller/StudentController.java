package Controller;

import Entity.Student;
import Service.StudentService;

import java.util.Scanner;

public class StudentController {
    Method method = new Method();
    private StudentService service = new StudentService();
    private Scanner scanner = new Scanner(System.in);
    public void run() throws Exception{
        while(true){
            System.out.println("1.add student");
            System.out.println("2.View student by id ");
            System.out.println("3.View all");
            System.out.println("4.Update student");
            System.out.println("5.delete");
            System.out.println("6.exit");
        int choice=0;
        choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice){
            case 3 -> method.findAll();
            case 6 -> {return;}
            case 1 -> method.add();
            case 4->method.update();
            case 2-> method.viewStudentById();
            case 5 -> method.delete();
        }
        }
    }
}
