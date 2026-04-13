import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
            int choice =0;
            int number =0;
        DongVatService service = new DongVatService();
        do{
        System.out.println("1.nhap");
        System.out.println("2.xuat");
        System.out.println("3.tim kiem");
        System.out.println("4.thoat");
         try{
         choice = Integer.parseInt(scanner.nextLine());
        switch(choice){
            case 1:
                service.nhap();
                System.out.println("please enter zero to continue:");
                number = Integer.parseInt(scanner.nextLine());
            if (number==0){
                service.nhap();
            }
            break;
            case 2:
             service.xuat();
                System.out.println("please enter zero to continue:");
                number = Integer.parseInt(scanner.nextLine());
                if (number==0){
                    service.xuat();
                }
             break;
            case 3:
             service.timkiem();
                System.out.println("please enter zero to continue:");
                number = Integer.parseInt(scanner.nextLine());
                if (number==0){
                    service.timkiem();
                }
             break;
            case 4:
                System.out.println("exit the programming");
            default:{
              System.out.println("please enter a number from 1 to 4:");
             }
        }
          }catch(Exception e){
                System.out.println("please enter the number:");
            }
        }while(choice!=4);
    }
}