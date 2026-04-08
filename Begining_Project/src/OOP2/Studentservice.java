package OOP2;

import java.util.ArrayList;
import java.util.Scanner;

public class Studentservice {
    Scanner scanner = new Scanner(System.in);
    ArrayList<Students> list = new ArrayList<>();
    public void addStudent(){
        System.out.println("please add a student id:");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("please add a student name:");
        String name = scanner.nextLine();
        System.out.println("please add a student code:");
        String code = scanner.nextLine();
        System.out.println("please add a student score C:");
        int C = scanner.nextInt();
        scanner.nextLine();
        System.out.println("please add a student score Java1:");
        int Java1 = scanner.nextInt();
        System.out.println();
        System.out.println("please add a student score English:");
        int English = scanner.nextInt();
        scanner.nextLine();
        Students students = new Students();
        students.setId(id);
        students.setName(name);
        students.setCode(code);
        students.setC(C);
        students.setJava1(Java1);
        students.setEnglish(English);
        list.add(students);

    }
public void removeStudent(){
    System.out.println("please enter a ID");
    int ID = scanner.nextInt();
    for (int i = 0; i < list.size(); i++) {
        if (list.get(i).id == ID) {
            list.remove(i);
            break;
        }
    }
    System.out.println("the student have be remove sucessfull");
}
public void changestudent(){
    System.out.println("pleae enter the id that you want to change:");
    int ID = scanner.nextInt();
    for (int i = 0; i < list.size(); i++) {
        if (list.get(i).id == ID) {
            System.out.println("new name :");
            String name = scanner.nextLine();
            System.out.println("new code:");
            String code = scanner.nextLine();
            System.out.println("new score C:");
            int C = scanner.nextInt();
            scanner.nextLine();
            System.out.println("new score Java1:");
            int Java1 = scanner.nextInt();
            scanner.nextLine();
            System.out.println("new score English:");
            int English = scanner.nextInt();
            scanner.nextLine();
            list.get(i).setName(name);
            list.get(i).setCode(code);
            list.get(i).setC(C);
            list.get(i).setJava1(Java1);
            list.get(i).setEnglish(English);
            break;
        }
    }
    }
    public void showStudent(){
        for(int i=0;i< list.size();i++){
            System.out.println(list.get(i));
        }
    }
}
