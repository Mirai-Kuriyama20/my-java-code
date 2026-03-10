import java.util.ArrayList;
import java.util.Scanner;
public class menu {
    public static void main(String[] args) {
        //nhap du lieu vao array_list
        ArrayList ngoctrai = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int luachon;
        do {
            System.out.println("");

            System.out.println("Y1. Nhập danh sách nhân viên từ bàn phím.\n"
                    + "Y2. Xuất danh sách nhân viên ra màn hình.\n"
                    + "3.Thoat.\n");
            System.out.println("Mời mày ra lệnh");
            luachon = Integer.parseInt(scanner.nextLine());

            switch (luachon) {
                case 1: {
                    // bat dau nhap tu ban phim va tao nhung doi tuong ConNguoi,sau do add vao ArrayList
                    System.out.println("Nhap Ten");
                    String ten = scanner.nextLine();
                    System.out.println("Nhap quoc tich");
                    String quoctich = scanner.nextLine();
                    System.out.println("Nhap tuoi");
                    int tuoi = scanner.nextInt();
                    System.out.println("Nhap gioi tinh");
                    String gioitinh = scanner.nextLine();
                    System.out.println("Con song khong ?");
                    boolean song = scanner.nextBoolean();
                    // tao doi tuong dua tren da nhap o tren
                    ConNguoi conNguoi = new ConNguoi();
                    conNguoi.setTen(ten);
                    conNguoi.setTuoi(tuoi);
                    conNguoi.setGioiTinh(gioitinh);
                    conNguoi.setQuocTich(quoctich);
                    conNguoi.setConSongKhong(song);
                    if (true) {
                        System.out.println("song");
                    } else {
                        System.out.println("chet");
                    }
                    //Them doi tuong vua tao vao Array_List
                    ngoctrai.add(conNguoi);
                    break;
                }
                case 2: {
                    // xuat danh sach
                    for (int index = 0; index < ngoctrai.size(); index++) {
                        System.out.println(ngoctrai.get(index));
                    }
                    break;
                }
                case 3: {
                    break;
                }
                default: {
                    System.out.println("xin moi nhap lai:");
                }
            }
        } while (luachon != 3);
        scanner.close();
    }
}
