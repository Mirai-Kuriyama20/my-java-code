package problem;

import java.util.Scanner;

public class Problem12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("please enter the number :");
       int number = scanner.nextInt();
        total(number);
    }
    public static void  total(int number){
          int num =0;
      while(number>0){
          int remain = number%10;
       num+=remain;
       number =number/10;
      }
        System.out.println(num);
    }
}


