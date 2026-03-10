import java.util.*;

public class QLNV {
    private ArrayList<NhanVien> list = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Y1
    public void nhap() {
        System.out.println("1. Hành chính | 2. Tiếp thị | 3. Trưởng phòng");
        int loai = Integer.parseInt(sc.nextLine());

        System.out.print("Mã NV: ");
        String ma = sc.nextLine();
        System.out.print("Họ tên: ");
        String ten = sc.nextLine();
        System.out.print("Lương: ");
        double luong = Double.parseDouble(sc.nextLine());

        if (loai == 1) {
            list.add(new NhanVien(ma, ten, luong));
        } else if (loai == 2) {
            System.out.print("Doanh số: ");
            double ds = Double.parseDouble(sc.nextLine());
            System.out.print("Huê hồng: ");
            double hh = Double.parseDouble(sc.nextLine());
            list.add(new TiepThi(ma, ten, luong, ds, hh));
        } else {
            System.out.print("Lương trách nhiệm: ");
            double tn = Double.parseDouble(sc.nextLine());
            list.add(new TruongPhong(ma, ten, luong, tn));
        }
    }

    // Y2
    public void xuat() {
        System.out.printf(
                "%-10s %-20s %10s %10s %10s\n",
                "Mã", "Họ tên", "Lương", "Thu nhập", "Thuế"
        );
        for (NhanVien nv : list) nv.xuat();
    }

    // Y3
    public void timTheoMa() {
        System.out.print("Nhập mã: ");
        String ma = sc.nextLine();
        for (NhanVien nv : list)
            if (nv.getMaNV().equalsIgnoreCase(ma))
                nv.xuat();
    }

    // Y4
    public void xoaTheoMa() {
        System.out.print("Nhập mã cần xóa: ");
        String ma = sc.nextLine();
        list.removeIf(nv -> nv.getMaNV().equalsIgnoreCase(ma));
    }

    // Y5
    public void capNhat() {
        System.out.print("Nhập mã cần cập nhật: ");
        String ma = sc.nextLine();
        for (NhanVien nv : list) {
            if (nv.getMaNV().equalsIgnoreCase(ma)) {
                System.out.print("Tên mới: ");
                nv.setHoTen(sc.nextLine());
                System.out.print("Lương mới: ");
                nv.setLuong(Double.parseDouble(sc.nextLine()));
            }
        }
    }

    // Y6
    public void timTheoLuong() {
        System.out.print("Từ: ");
        double min = Double.parseDouble(sc.nextLine());
        System.out.print("Đến: ");
        double max = Double.parseDouble(sc.nextLine());

        for (NhanVien nv : list)
            if (nv.getThuNhap() >= min && nv.getThuNhap() <= max)
                nv.xuat();
    }

    // Y7
    public void sapXepTen() {
        list.sort(Comparator.comparing(NhanVien::getHoTen));
    }

    // Y8
    public void sapXepThuNhap() {
        list.sort(Comparator.comparing(NhanVien::getThuNhap));
    }

    // Y9
    public void top5Thue() {
        list.sort((a, b) ->
                Double.compare(b.getThueThuNhap(), a.getThueThuNhap()));
        for (int i = 0; i < Math.min(5, list.size()); i++)
            list.get(i).xuat();
    }
}
