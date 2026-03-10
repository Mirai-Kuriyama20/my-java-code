import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConNghienservice service = new ConNghienservice();
        int luachon = 0;
        do {
            try{ // try catch sinh ra de ngan ngua bat cu hanh vi code nao co the gay chet chuong trinh
            System.out.println("1.nhap");
            System.out.println("2.xuat");
            System.out.println("3.timkiem");
            System.out.println("4.thoat ");
            System.out.println("5.sap xep ");
            luachon = Integer.parseInt(scanner.nextLine());
            switch (luachon) {
                case 1: {
                    service.nhap();
                    break;
                }
                case 2: {
                    service.xuat();
                    break;
                }
                case 3: {
                    service.timkiem();
                    break;
                }
                case 4: {
                    System.out.println("thoat chuong trinh");
                    break;
                }
                case 5:{
                    break;
                }
                default: {
                    System.out.println("xin may nhap lai tu 1 den 4");
                }
            }

            } catch(Exception e){
                System.out.println("ngu nhu con bo"+e);
            }
        } while (luachon != 4);
    }
}