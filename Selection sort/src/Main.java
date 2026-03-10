import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QLNV ql = new QLNV();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhập nhân viên");
            System.out.println("2. Xuất danh sách");
            System.out.println("3. Tìm theo mã");
            System.out.println("4. Xóa theo mã");
            System.out.println("5. Cập nhật theo mã");
            System.out.println("6. Tìm theo lương");
            System.out.println("7. Sắp xếp theo tên");
            System.out.println("8. Sắp xếp theo thu nhập");
            System.out.println("9. Top 5 thuế cao nhất");
            System.out.println("0. Thoát");

            int chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1 -> ql.nhap();
                case 2 -> ql.xuat();
                case 3 -> ql.timTheoMa();
                case 4 -> ql.xoaTheoMa();
                case 5 -> ql.capNhat();
                case 6 -> ql.timTheoLuong();
                case 7 -> ql.sapXepTen();
                case 8 -> ql.sapXepThuNhap();
                case 9 -> ql.top5Thue();
                case 0 -> System.exit(0);
            }
        }
    }
}
