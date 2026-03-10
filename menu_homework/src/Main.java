import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Math area = new Math();
        Main number = new Main();
        int choice = 0;
        do{
            System.out.println("1.area of rectangle:");
            System.out.println("2.area of circle:");
            System.out.println("3.area of square:");
            System.out.println("4.exit");
             choice = scanner.nextInt();
             switch(choice){
                 case 1:{
                     System.out.println("please enter the length and the width");
                  double   a = scanner.nextDouble();
                   double  b = scanner.nextDouble();
                   System.out.println( area.rectangle(a,b));
                 break;
                 }
                 case 2:{
                     System.out.println("please eneter your radius");
                     double  r = scanner.nextDouble();
                     System.out.println(area.circle(r));

                     break;
                 }
                 case 3:{
                     System.out.println("please enter your length");
                     double  l = scanner.nextDouble();
                     System.out.println(area.sqaure(l));

                     break;
                 }
                 case 4:{
                     System.out.println("exit");
                     break;
                 }
                 default:{
                     System.out.println("please enter again");
                 }
             }

        }while(choice!=4);

    }
}