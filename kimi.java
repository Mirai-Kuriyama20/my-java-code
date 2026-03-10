import java.util.Scanner;
public class kimi {
    public static void main(String[] args){
  Cars car = new Cars();
  car.drive();
  car.license();
  int a;
  Scanner scanner = new Scanner(System.in);
  System.out.print("please enter your name:");
    a = scanner.nextInt();
  if(a>50){
      System.out.println("ban la ke chien thang");
  }
  else if(a<30){
      System.out.println(" ban la ke thua cuoc");
  }
  else {
      System.out.println("Hoi lau roi do");
  }

 switch(a){
     case 10:{
          System.out.println("concac");
          break;
      }
     case 20:{
          System.out.println("conbuom");
          break;
      }
     case 30:{
         System.out.println("conca");
         break;
     }
     case 40:{
         System.out.println("conchim");
         break;
     }
     default:{
          System.out.println("nothing");
      }
 }
 scanner.close();
 }
   }