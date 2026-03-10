import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QLNV ql = new QLNV();
        int chon;

        do {
            System.out.println("===== MENU QUẢN LÝ NHÂN SỰ =====");
            System.out.println("1. Nhập danh sách nhân viên");
            System.out.println("2. Xuất danh sách nhân viên");
            System.out.println("3. Tìm nhân viên theo mã");
            System.out.println("4. Xóa nhân viên theo mã");
            System.out.println("5. Cập nhật nhân viên theo mã");
            System.out.println("6. Tìm nhân viên theo khoảng lương");
            System.out.println("7. Sắp xếp nhân viên theo họ tên");
            System.out.println("8. Sắp xếp nhân viên theo thu nhập");
            System.out.println("9. Xuất 5 nhân viên thuế cao nhất");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            chon = sc.nextInt();

            switch (chon) {
                case 1: ql.nhap(); break;
                case 2: ql.xuat(); break;
                case 3: ql.timTheoMa(); break;
                case 4: ql.xoaTheoMa(); break;
                case 5: ql.capNhatTheoMa(); break;
                case 6: ql.timTheoLuong(); break;
                case 7: ql.sapXepTheoTen(); break;
                case 8: ql.sapXepTheoThuNhap(); break;
                case 9: ql.top5ThueCao(); break;
                case 0: System.out.println("Thoát chương trình"); break;
                default: System.out.println("Chọn sai chức năng!");
            }

        } while (chon != 0);
    }
}
