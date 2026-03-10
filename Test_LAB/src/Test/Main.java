package Test;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int luachon = 0;
        MayBayserivce service = new MayBayserivce();

   do{
       System.out.println("1.nhap");
       System.out.println("2.xuat");
       System.out.println("3.timkiem");
       System.out.println("4.thoat");
       luachon = sc.nextInt();
    switch(luachon){
        case 1:{
            service.nhap();
            break; }
        case 2:{
            service.xuat();
            break;}
        case 3:{
            service.timkiem();
            break; }
        case 4:{
            System.out.println("thoat chuong trinh"); }
        default:{
            System.out.println("xin ban nhap lai");}
    }
}while(luachon!=4);


    }
}
