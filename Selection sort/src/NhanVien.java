public class NhanVien {
    private String maNV;
    private String hoTen;
    private double luong;

    public NhanVien() {}

    public NhanVien(String maNV, String hoTen, double luong) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.luong = luong;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public double getLuong() {
        return luong;
    }

    public void setLuong(double luong) {
        this.luong = luong;
    }

    public double getThuNhap() {
        return luong;
    }

    public double getThueThuNhap() {
        double thuNhap = getThuNhap();
        if (thuNhap < 10000000) return 0;
        else if (thuNhap < 15000000) return thuNhap * 0.1;
        else if (thuNhap < 20000000) return thuNhap * 0.12;
        else return thuNhap * 0.15;
    }

    public void xuat() {
        System.out.printf(
                "%-10s %-20s %10.0f %10.0f %10.0f\n",
                maNV, hoTen, luong, getThuNhap(), getThueThuNhap()
        );
    }
}
