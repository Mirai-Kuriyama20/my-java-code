import java.util.ArrayList;
import java.util.Scanner;

public class MonAnService {
    ArrayList<MonAn> list = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    public void nhap(){
        System.out.println("vui long nhap ma:");
        String ma = scanner.nextLine();
        System.out.println("vui long nhap ten:");
        String ten = scanner.nextLine();
        System.out.println("vui long nhap gia:");
        double gia =Double.parseDouble(scanner.nextLine());
        while(gia<0){
            System.out.println("vui long nhap gia bang so duong:");
             gia =Double.parseDouble(scanner.nextLine());
        }
        System.out.println("vui long nhap trang thai");
        int trangthai = Integer.parseInt(scanner.nextLine());

        MonAn monAn = new MonAn();
        monAn.setMa(ma);
        monAn.setTen(ten);
        monAn.setGia(gia);
        monAn.setTrangthai(trangthai);
        list.add(monAn);
    }
    public void xuat() {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }
    public void sapxep(){
    }
    }

