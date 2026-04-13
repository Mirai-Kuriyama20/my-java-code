package Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService();
  Scanner scanner = new Scanner(System.in);
  int choice =0;
  do{
        System.out.println("1.add student");
        System.out.println("2.get student");
        System.out.println("3.find student by id ");
        System.out.println("4.change student by the id");
        System.out.println("5.delete student by the id");
        System.out.println("6.exit the progaming");
        try{
            System.out.print(" please enter a number:");
        choice = Integer.parseInt(scanner.nextLine());
        switch (choice){
            case 1:

                break;
            case 2:
                //service
                break;
            case 3:
                //
                break;
            case 4:
                //
                break;
            case 5:
                //
                break;
            case 6:
                System.out.println("exit");
            default:{
                System.out.println("please enter a number");
            }
            }
        }catch(Exception e){
            System.out.println("please ennter again");
        }
  }while( choice==6);
        }
    }

