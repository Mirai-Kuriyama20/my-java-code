
public class DongVat{
    public String maDongvat;
    public String tenDongVat;
    public int canNang;
    public String noiSong;

    public DongVat() {
    }

    public DongVat(String maDongvat, String tenDongVat, int canNang, String noiSong) {
        this.maDongvat = maDongvat;
        this.tenDongVat = tenDongVat;
        this.canNang = canNang;
        this.noiSong = noiSong;
    }

    public String getMaDongvat() {
        return maDongvat;
    }

    public void setMaDongvat(String maDongvat) {
        this.maDongvat = maDongvat;
    }

    public String getTenDongVat() {
        return tenDongVat;
    }

    public void setTenDongVat(String tenDongVat) {
        this.tenDongVat = tenDongVat;
    }

    public int getCanNang() {
        return canNang;
    }

    public void setCanNang(int canNang) {
        this.canNang = canNang;
    }

    public String getNoiSong() {
        return noiSong;
    }

    public void setNoiSong(String noiSong) {
        this.noiSong = noiSong;
    }

    @Override
    public String toString() {
        return "DongVat{" +
                "maDongvat='" + maDongvat + '\'' +
                ", tenDongVat='" + tenDongVat + '\'' +
                ", canNang=" + canNang +
                ", noiSong='" + noiSong + '\'' +
                '}';
    }
}
