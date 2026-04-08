package math;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MathSerivce mathSerivce = new MathSerivce();
        int choice =0;
        do {
            Scanner scanner = new Scanner(System.in);
            System.out.println("1.addtion");
            System.out.println("2.subtraction");
            System.out.println("3.multiplication");
            System.out.println("4.divison");
            System.out.println("5.exit");
            System.out.println("please enter a choice");
             choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> System.out.println(mathSerivce.addtion());
                case 2 -> System.out.println(mathSerivce.subtraction());
                case 3 -> System.out.println(mathSerivce.multiplication());
                case 4 -> System.out.println(mathSerivce.divison());
                case 5 -> System.out.println("exit");
                default -> System.out.println("please enter the number 1 to 5");
            }
        }while(choice!=5);
    }
}
