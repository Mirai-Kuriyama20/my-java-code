
public class MonAn {
 public String ma;
 public String ten;
 public double gia;
 public int trangthai;

    public MonAn() {
    }

    public MonAn(String ma, String ten, double gia, int trangthai) {
        this.ma = ma;
        this.ten = ten;
        this.gia = gia;
        this.trangthai = trangthai;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public int getTrangthai() {
        return trangthai;
    }

    public void setTrangthai(int trangthai) {
        this.trangthai = trangthai;
    }

    @Override
    public String toString() {
        return "MonAn{" +
                "ma='" + ma + '\'' +
                ", ten='" + ten + '\'' +
                ", gia=" + gia +
                ", trangthai=" + trangthai +
                '}';
    }
}
