import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DongVatService service = new DongVatService();
        int luachon = 0;
        int so =0;
        do{
        System.out.println("1. Nhập thông tin đối tượng.");
        System.out.println("2. Hiển thị danh sách đối tượng.");
        System.out.println(" 3. Tìm kiếm trong khoảng cân nặng.");
        System.out.println(" 4. Thoát.");
        try{
        luachon = Integer.parseInt(scanner.nextLine());
        switch(luachon){
        case 1:
            service.Nhap();
            System.out.println("Xin moi nhap so 0 de co the nhap lai");
            so = Integer.parseInt(scanner.nextLine());
            if(so==0){
                service.Nhap();
            }

           break;
        case 2:
        service.Xuat();
            System.out.println("Xin moi nhap so 0 de co the nhap lai");
            so = Integer.parseInt(scanner.nextLine());
            if(so==0){
                service.Xuat();
            }
        break;
        case 3:
        service.Timkiem();
            System.out.println("Xin moi nhap so 0 de co the nhap lai");
            so = Integer.parseInt(scanner.nextLine());
            if(so==0){
                service.Timkiem();
            }
        break;
        case 4:
        System.out.println("ban da thoat chuong trinh");
        break;
        default:
            System.out.println("xin moi nhap lai so tu 1 den 4");
        }
    }catch(Exception e){
            System.out.println("xin moi ban so");
            }
        }while(luachon!=4);

        }
    }
