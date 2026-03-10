import Haisan.haisanserivce;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        haisanserivce kimi= new haisanserivce();
        int luachon = 0;
        do {
            System.out.println("1.nhap");
            System.out.println("2.xuat");
            System.out.println("3.timkiem");
            System.out.println("4.sapxep");
            System.out.println("5.thoat");
            luachon = scanner.nextInt();
            switch (luachon) {
                case 1: {
                kimi.nhap();
                    break;
                }
                case 2: {
                    break;
                }
                case 3:{
                    break;
                }
                case 4:{
                    break;
                }
                default:{
                    System.out.println("Xin moi nhap lai:");
                }
            }

        } while (luachon != 4);
    }
}