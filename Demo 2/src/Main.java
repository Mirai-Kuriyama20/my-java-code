import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try{
      Scanner scanner = new Scanner(System.in);
      System.out.println("Enter the whole number to divide: ");
      int x = scanner.nextInt();
      System.out.println("Enter the whole number to divide by");
      int y = scanner.nextInt();

      int z =x/y;
      System.out.println(z);}catch(Exception e){
            System.out.println(" you can't not divide by zero");
        }
    }
}