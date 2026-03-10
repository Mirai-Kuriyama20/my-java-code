import java.util.ArrayList;
import java.util.Scanner;

public class PhimService {
    ArrayList<Phim> phim = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    public void nhap() {
        System.out.print("Nhap ma phim: ");
        String ten = scanner.nextLine();

        System.out.print("Nhap ten phim: ");
        String tenPhim = scanner.nextLine();

        System.out.print("The loai phim: ");
        String loaiPhim = scanner.nextLine();
        System.out.println("Thoi Luong:");
        int thoiGian = scanner.nextInt();

        // tạo đối tượng
        Phim doituong = new Phim();
        doituong.setMaPhim(ten);
        doituong.setTenPhim(tenPhim);
        doituong.setTheLoai(loaiPhim);
        doituong.setThoiLuong(thoiGian);


        // thêm vào danh sách
        phim.add(doituong);
    }
    public void xuat() {
        for (int vitri = 0; vitri < phim.size(); vitri++) {
            System.out.println(phim.get(vitri));
        }
    }

    public void timkiem() {
         System.out.print("Nhập thời lượng X: ");
        int x = scanner.nextInt();
      do{
           System.out.println("Phim có thời lượng lớn hơn " + x + ":");
           for (Phim p : phim) {
               if (p.getThoiLuong() > x) {
                   System.out.println(p);

           }
       }
    }while(x<0);
    }}