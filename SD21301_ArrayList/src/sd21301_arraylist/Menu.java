package sd21301_arraylist;

import java.util.Scanner;

public class Menu {
public static void main(String[] args ){
    Scanner scanner = new Scanner(System.in);
    maybayservice serivce = new maybayservice();
    int luachon = 0;
    do{
        System.out.println("1.nhap");
        System.out.println("2.xuat");
        System.out.println("3.timkiem");
        System.out.println("4.thoat");
        luachon = scanner.nextInt();
        switch(luachon){
            case 1:{
                serivce.nhap();
                break;
            }
            case 2:{
                serivce.xuat();
                break;
            }
            case 3:{
                serivce.timkiem();
                break;
            }
            case 4:{
                System.out.println("thoat");
                break;
            }
            default:{
                System.out.println("moi ban nhap lai");
            }
        }
    }while(luachon!=4);

}
}