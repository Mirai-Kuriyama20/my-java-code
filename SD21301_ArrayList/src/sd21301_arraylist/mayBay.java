package sd21301_arraylist;

public class mayBay {
    String ten;
    int ghe;
    boolean coBayDuocKhong;

    public mayBay() {
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getGhe() {
        return ghe;
    }

    public void setGhe(int ghe) {
        this.ghe = ghe;
    }

    public boolean isCoBayDuocKhong() {
        return coBayDuocKhong;
    }

    public void setCoBayDuocKhong(boolean coBayDuocKhong) {
        this.coBayDuocKhong = coBayDuocKhong;
    }

    @Override
    public String toString() {
        return "mayBay{" +
                "ten='" + ten + '\'' +
                ", ghe=" + ghe +
                ", coBayDuocKhong=" + coBayDuocKhong +
                '}';
    }
}