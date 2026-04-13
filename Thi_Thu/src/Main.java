import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        DongVatService service = new DongVatService();
        int luachon=0;
        int so =0;
        do{
        System.out.println("1. Nhập thông tin đối tượng.");
        System.out.println("2. Hiển thị danh sách đối tượng.");
        System.out.println("3. Tìm kiếm trong khoảng cân nặng.");
        System.out.println("4. Thoát.");
        try{
        luachon = Integer.parseInt(scanner.nextLine());
        switch (luachon){
            case 1:
               service.nhap();
               System.out.println("ban co muon tiep tuc khong nhap 0 de tiep tuc:");
               so = scanner.nextInt();
               if(so==0){
                   service.nhap();
               }
                break;
            case 2:
                service.xuat();
                System.out.println("ban co muon tiep tuc khong nhap 1 de tiep tuc:");
                so = scanner.nextInt();
                if(so==1){
                    service.xuat();
                }
                break;
            case 3:
                service.timkiem();
                System.out.println("ban co muon tiep tuc khong nhap 2 de tiep tuc:");
                so = scanner.nextInt();
                if(so==2){
                    service.timkiem();
                }
                break;
            case 4:
                System.out.println("thoat chuong trinh");
                break;
            default:
        System.out.println("xin moi nhap lai");
        }
            }catch(Exception e){
            System.out.println("xin moi nhap lai");
        }
        }while(luachon!=4);
    }

}
