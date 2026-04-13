public class Dong_vat {
       String maDongVat;
       String tenDongVat;
       int canNang;
       String noiSong;

    public Dong_vat() {
    }

    public Dong_vat(String maDongVat, String tenDongVat, int canNang, String noiSong) {
        this.maDongVat = maDongVat;
        this.tenDongVat = tenDongVat;
        this.canNang = canNang;
        this.noiSong = noiSong;
    }

    public String getMaDongVat() {
        return maDongVat;
    }

    public void setMaDongVat(String maDongVat) {
        this.maDongVat = maDongVat;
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
        return "Dong_vat{" +
                "maDongVat='" + maDongVat + '\'' +
                ", tenDongVat='" + tenDongVat + '\'' +
                ", canNang=" + canNang +
                ", noiSong='" + noiSong + '\'' +
                '}';
    }
}
