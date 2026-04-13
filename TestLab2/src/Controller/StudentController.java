package Controller;

import Entity.Student;
import Service.StudentService;

import java.util.Scanner;

public class StudentController {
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
            case 3 -> service.findAll().forEach(student -> System.out.println(student));
            case 6 -> {return;}
            case 1 ->{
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
            case 4->{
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
        }
        }
    }
}
