public class TiepThi extends NhanVien {
    private double doanhSo;
    private double hueHong;

    public TiepThi() {}

    public TiepThi(String maNV, String hoTen, double luong,
                   double doanhSo, double hueHong) {
        super(maNV, hoTen, luong);
        this.doanhSo = doanhSo;
        this.hueHong = hueHong;
    }

    @Override
    public double getThuNhap() {
        return getLuong() + doanhSo * hueHong;
    }
}
