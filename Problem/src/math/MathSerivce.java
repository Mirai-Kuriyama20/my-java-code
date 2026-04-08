package math;

import java.util.Scanner;

public class MathSerivce {
    public double addtion(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter the 2 number");
        double number1 = Integer.parseInt(scanner.nextLine());
        double number2 = Integer.parseInt(scanner.nextLine());
        return number1+number2;
    }
    public double subtraction(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter the 2 number");
        double number1 = Integer.parseInt(scanner.nextLine());
        double number2 = Integer.parseInt(scanner.nextLine());
        return  number1-number2;
    }
    public double multiplication(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter the 2 number");
        double number1 = Integer.parseInt(scanner.nextLine());
        double number2 = Integer.parseInt(scanner.nextLine());
        return  number1*number2;
    }
    public double divison(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter the 2 number");
        double number1 = Integer.parseInt(scanner.nextLine());
        double number2 = Integer.parseInt(scanner.nextLine());
        return  number1-number2;
    }
}
