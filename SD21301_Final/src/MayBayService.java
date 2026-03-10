import java.util.ArrayList;
import java.util.Scanner;

public class MayBayService {
    ArrayList<MayBay> listMayBay = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void nhap() {
        System.out.print("Nhap ten: ");
        String ten = sc.nextLine();

        System.out.print("Nhap so ghe: ");
        int ghe = Integer.parseInt(sc.nextLine());

        System.out.print("Con bay duoc khong (co/khong): ");
        String conBayDuocKhong = sc.nextLine();

        // tạo đối tượng
        MayBay doituong = new MayBay();
        doituong.setTen(ten);
        doituong.setGhe(ghe);
        doituong.setConbayduockhong(conBayDuocKhong.equalsIgnoreCase("co"));

        // thêm vào danh sách
        listMayBay.add(doituong);
    }

    public void xuat() {
        for (int vitri = 0; vitri < listMayBay.size(); vitri++) {
            System.out.println(listMayBay.get(vitri));
        }
    }

    public void timkiem() {
        System.out.print("Nhap ten can tim: ");
        String tenCanTim = sc.nextLine();
        for (MayBay mb : listMayBay) {
            if (mb.getTen().contains(tenCanTim)) {
                System.out.println(mb);
            }
        }
    }
}
