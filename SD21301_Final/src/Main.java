import java.security.Provider;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
     MayBayService service = new MayBayService(); // tạo đối tượng Service
        int luachon;

        do {
            System.out.println("1. Nhap");
            System.out.println("2. Xuat");
            System.out.println("3. Tim kiem");
            System.out.println("4. Thoat");
            System.out.print("Lua chon: ");
            luachon = Integer.parseInt(sc.nextLine());

            switch (luachon) {
                case 1: {
                    service.nhap();// call input method
                    break;
                }
                case 2: {
                    service.xuat();// display data
                    break;
                }
                case 3: {
                    service.timkiem();// search data
                    break;
                }
                case 4: {
                    System.out.println("Thoat chuong trinh");
                    break;
                }
                default: {
                    System.out.println("Lua chon khong hop le");// run if the used enter the wrong number
                }
            }
        } while (luachon != 4);
    }
}
