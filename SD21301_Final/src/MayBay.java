public class MayBay {
    private String ten;
    private int ghe;
    private boolean conbayduockhong;



    public MayBay() {
        this.ten = "unknown";
    }
    public MayBay(String ten, int ghe, boolean conbayduockhong) {
        this.ten = ten;
        this.ghe = ghe;
        this.conbayduockhong = conbayduockhong;
    }

    public String getTen() {
        return ten; // Gets (returns) the value of Ten
    }

    public void setTen(String ten) {
        this.ten = ten;//Sets (Changed) the value of ten
    }

    public int getGhe() {
        return ghe;
    }

    public void setGhe(int ghe) {
        this.ghe = ghe;
    }

    public boolean isConbayduockhong() {
        return conbayduockhong;
    }

    public void setConbayduockhong(boolean conbayduockhong) {
        this.conbayduockhong = conbayduockhong;
    }

    @Override
    public String toString() {
        return "MayBay{" +
                "ten='" + ten + '\'' +
                ", ghe=" + ghe +
                ", conbayduockhong=" + conbayduockhong +
                '}';
    }
}
