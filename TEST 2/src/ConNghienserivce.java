import java.util.ArrayList;
import java.util.Scanner;

public class ConNghienservice {

    ArrayList<conNghien> connghiens = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    public void nhap() {
        System.out.println("xin moi nhap ma:");
        String ma = scanner.nextLine();

        System.out.println("xin moi nhap ten:");
        String ten = scanner.nextLine();

        System.out.println("xin moi nhap tuoi:");
        int tuoi = scanner.nextInt();

        System.out.println("so nam nghien la:");
        int namnghien = scanner.nextInt();
        scanner.nextLine(); // tránh lỗi trôi dòng

        conNghien doituong = new conNghien();
        doituong.setMa(ma);
        doituong.setTen(ten);
        doituong.setTuoi(tuoi);
        doituong.setSonamnghien(namnghien);

        connghiens.add(doituong);
    }

    public void xuat() {
        for (int i = 0; i < connghiens.size(); i++) {
            System.out.println(connghiens.get(i));
        }
    }

    public void timkiem() {
        System.out.println("moi nhap cho can tim:");
        String tenCanTim = scanner.nextLine();

        for (conNghien mb : connghiens) {
            if (mb.getTen().contains(tenCanTim)) {
                System.out.println(mb);
            }
        }
    }
}

