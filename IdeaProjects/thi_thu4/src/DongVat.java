public class DongVat {
    public String maDongVat;
    public  String tenDongVat;
    public int canNang;
    public String noiSong;

    public DongVat() {
    }

    public DongVat(String maDongVat, String tenDongVat, int canNang, String noiSong) {
        this.maDongVat = maDongVat;
        this.tenDongVat = tenDongVat;
        this.canNang = canNang;
        this.noiSong = noiSong;
    }

    public String getNoiSong() {
        return noiSong;
    }

    public void setNoiSong(String noiSong) {
        this.noiSong = noiSong;
    }

    public int getCanNang() {
        return canNang;
    }

    public void setCanNang(int canNang) {
        this.canNang = canNang;
    }

    public String getTenDongVat() {
        return tenDongVat;
    }

    public void setTenDongVat(String tenDongVat) {
        this.tenDongVat = tenDongVat;
    }

    public String getMaDongVat() {
        return maDongVat;
    }

    public void setMaDongVat(String maDongVat) {
        this.maDongVat = maDongVat;
    }

    @Override
    public String toString() {
        return "DongVat{" +
                "maDongVat='" + maDongVat + '\'' +
                ", tenDongVat='" + tenDongVat + '\'' +
                ", canNang=" + canNang +
                ", noiSong='" + noiSong + '\'' +
                '}';
    }
}
