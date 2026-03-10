import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        DongVatSerivce serivce = new DongVatSerivce();
        int luachon =0;
        int number =0;
        Scanner scanner = new Scanner(System.in);
        do{
        System.out.println("1.nhap");
        System.out.println("2.xuat");
        System.out.println("3.timkiem");
        System.out.println("4.thoat");
        try{
        luachon = Integer.parseInt(scanner.nextLine());
    switch(luachon){
        case 1:
           serivce.nhap();
            System.out.println("please enter 0 to enter again:");
            number =Integer.parseInt(scanner.nextLine());
            if(number==0){
                serivce.nhap();
            }
            break;
        case 2:
            serivce.xuat();
            System.out.println("please enter 0 to enter again:");
            number =Integer.parseInt(scanner.nextLine());
            if(number==0){
                serivce.xuat();
            }
            break;
        case 3:
            serivce.timkiem();
            System.out.println("please enter 0 to enter again:");
            number =Integer.parseInt(scanner.nextLine());
            if(number==0){
                serivce.timkiem();
            }
            break;
        case 4:
            System.out.println("exit the program");
        default:
            System.out.println("please eneter the number for 1 to 4");
    }
        }catch(Exception e){
            System.out.println("please eneter the number");
        }
        }while(luachon!=4);
    }
}