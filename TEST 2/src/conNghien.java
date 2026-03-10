public class conNghien {

    private String ma;
    private String ten;
    private int tuoi;
    private int sonamnghiem;

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public int getSonamnghiem() {
        return sonamnghiem;
    }

    public void setSonamnghiem(int sonamnghiem) {
        this.sonamnghiem = sonamnghiem;
    }

    @Override
    public String toString() {
        return "Connghien{" +
                "ma='" + ma + '\'' +
                ", ten='" + ten + '\'' +
                ", tuoi=" + tuoi +
                ", sonamnghiem=" + sonamnghiem +
                '}';
    }
}
