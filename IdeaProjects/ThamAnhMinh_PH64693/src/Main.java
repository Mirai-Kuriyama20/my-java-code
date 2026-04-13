import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int luachon =0;
        int so =0;
        MonAnService service = new MonAnService();
        Scanner scanner = new Scanner(System.in);
        do{
        System.out.println("1.Nhập thông tin đối tượng.");
        System.out.println("2.Hiển thị danh sách đối tượng.");
        System.out.println("3.Sắp xếp danh sách theo điều kiện");
        System.out.println("4.Thoát");
        try{
        luachon = Integer.parseInt(scanner.nextLine());
        switch(luachon){
                case 1:
                service.nhap();
                    System.out.println("nhap so 0 de tiep tuc:");
                    so =Integer.parseInt(scanner.nextLine());
                    if(so==0){
                        service.nhap();
                    }
                break;
                case 2:
                service.xuat();
                    System.out.println("nhap so 0 de tiep tuc:");
                    so =Integer.parseInt(scanner.nextLine());
                    if(so==0){
                        service.xuat();
                    }
                break;
                case 3:
            service.sapxep();
                    System.out.println("nhap so 0 de tiep tuc:");
                    so =Integer.parseInt(scanner.nextLine());
                    if(so==0){
                        service.sapxep();
                    }
                break;
            case 4:
                System.out.println("thoat chuong trinh");
                break;
            default:{
                System.out.println("vui long tu 1 den 4:");
            }
        }
        }catch(Exception e){
            System.out.println("vui long nhap so");
        }
        }while(luachon!=4);
    }
}