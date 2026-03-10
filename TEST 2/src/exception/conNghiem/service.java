package exception.conNghiem;

import java.util.ArrayList;
import java.util.Scanner;

public class Connghienservice {

    ArrayList<Connghien> connghiens = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    // Nhập
    public void nhap() {
        System.out.print("Xin moi nhap ma: ");
        String ma = scanner.nextLine();

        System.out.print("Xin moi nhap ten: ");
        String ten = scanner.nextLine();

        System.out.print("Xin moi nhap tuoi: ");
        int tuoi = scanner.nextInt();

        System.out.print("So nam nghiem la: ");
        int namnghiem = scanner.nextInt();
        scanner.nextLine(); // tránh trôi dòng

        Connghien doituong = new Connghien();
        doituong.setMa(ma);
        doituong.setTen(ten);
        doituong.setTuoi(tuoi);
        doituong.setSonamnghiem(namnghiem);

        connghiens.add(doituong);
    }

    // Xuất
    public void xuat() {
        for (int i = 0; i < connghiens.size(); i++) {
            System.out.println(connghiens.get(i));
        }
    }

    // Tìm kiếm theo tên
    public void timkiem() {
        System.out.print("Moi nhap ten can tim: ");
        String tenCanTim = scanner.nextLine();

        for (Connghien cn : connghiens) {
            if (cn.getTen().contains(tenCanTim)) {
                System.out.println(cn);
            }
        }
    }
}

