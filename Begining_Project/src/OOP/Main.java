package OOP;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EmployeeSerivce employeeSerivce = new EmployeeSerivce();
        Scanner input = new Scanner(System.in);
        int choice =0;
        System.out.println("1.please enter your student information");
        System.out.println("2.show all the student");
        System.out.println("3.exit");
        choice = Integer.parseInt(input.nextLine());
        switch(choice){
            case 1 ->employeeSerivce.insert();
            case 2 -> employeeSerivce.show();
            case 3 -> System.out.println("exit the progarmming");
            default -> System.out.println("please enter a number ");
        }
    }
}
