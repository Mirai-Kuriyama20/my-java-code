package Haisan;

public class Haisan {
    private int Ma;
    private String ten;
    private int chieuCao;
    private Boolean coTuoiKhong;

    public Haisan(String ma, String ten, int chieucao, boolean isTuoi) {
    }

    public int getMa() {
        return Ma;
    }

    public void setMa(int ma) {
        Ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getChieuCao() {
        return chieuCao;
    }

    public void setChieuCao(int chieuCao) {
        this.chieuCao = chieuCao;
    }

    public Boolean getCoTuoiKhong() {
        return coTuoiKhong;
    }

    public void setCoTuoiKhong(Boolean coTuoiKhong) {
        this.coTuoiKhong = coTuoiKhong;
    }

    @Override
    public String toString() {
        return "Haisan.Haisan{" +
                "Ma=" + Ma +
                ", ten='" + ten + '\'' +
                ", chieuCao=" + chieuCao +
                ", coTuoiKhong=" + coTuoiKhong +
                '}';
    }
}
